package ma.mundia.msinscription.service;

import ma.mundia.msinscription.dto.InscriptionDTO;
import ma.mundia.msinscription.entity.Inscription;
import ma.mundia.msinscription.repository.InscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class InscriptionService {

    private final InscriptionRepository repo;
    private final RestTemplate restTemplate;

    public InscriptionService(InscriptionRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    // CREATE
    public InscriptionDTO save(Inscription i) {

        Map evenement;
        Map participant;

        try {
            evenement = restTemplate.getForObject(
                    "http://ms-evenement/api/events/" + i.getEvenementId(),
                    Map.class
            );

            participant = restTemplate.getForObject(
                    "http://ms-participant/api/participants/" + i.getParticipantId(),
                    Map.class
            );
        } catch (Exception e) {
            throw new RuntimeException("Événement ou participant introuvable / MS indisponible");
        }

        Inscription saved = repo.save(i);

        return new InscriptionDTO(
                saved.getId(),
                saved.getEvenementId(),
                evenement.get("titre").toString(),
                saved.getParticipantId(),
                participant.get("nom").toString()
        );
    }


    public List<InscriptionDTO> findAll() {
        return repo.findAll().stream().map(i -> {

            try {
                Map evenement = restTemplate.getForObject(
                        "http://ms-evenement/api/events/" + i.getEvenementId(),
                        Map.class
                );

                Map participant = restTemplate.getForObject(
                        "http://ms-participant/api/participants/" + i.getParticipantId(),
                        Map.class
                );

                return new InscriptionDTO(
                        i.getId(),
                        i.getEvenementId(),
                        evenement != null ? evenement.get("titre").toString() : "Événement supprimé",
                        i.getParticipantId(),
                        participant != null ? participant.get("nom").toString() : "Participant supprimé"
                );

            } catch (Exception e) {
                // 🔥 NE JAMAIS CASSER LE GET ALL
                return new InscriptionDTO(
                        i.getId(),
                        i.getEvenementId(),
                        "MS Evenement indisponible",
                        i.getParticipantId(),
                        "MS Participant indisponible"
                );
            }

        }).toList();
    }

    // READ BY ID
    public Optional<InscriptionDTO> findById(Long id) {
        return repo.findById(id).map(i -> {

            Map evenement = restTemplate.getForObject(
                    "http://ms-evenement/api/events/" + i.getEvenementId(),
                    Map.class
            );

            Map participant = restTemplate.getForObject(
                    "http://ms-participant/api/participants/" + i.getParticipantId(),
                    Map.class
            );

            return new InscriptionDTO(
                    i.getId(),
                    i.getEvenementId(),
                    evenement.get("titre").toString(),
                    i.getParticipantId(),
                    participant.get("nom").toString()
            );
        });
    }

    // UPDATE
    public Optional<InscriptionDTO> update(Long id, Inscription i) {
        return repo.findById(id).map(existing -> {
            existing.setEvenementId(i.getEvenementId());
            existing.setParticipantId(i.getParticipantId());

            Inscription saved = repo.save(existing);

            Map evenement = restTemplate.getForObject(
                    "http://ms-evenement/api/events/" + saved.getEvenementId(),
                    Map.class
            );

            Map participant = restTemplate.getForObject(
                    "http://ms-participant/api/participants/" + saved.getParticipantId(),
                    Map.class
            );

            return new InscriptionDTO(
                    saved.getId(),
                    saved.getEvenementId(),
                    evenement.get("titre").toString(),
                    saved.getParticipantId(),
                    participant.get("nom").toString()
            );
        });
    }

    // DELETE
    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
