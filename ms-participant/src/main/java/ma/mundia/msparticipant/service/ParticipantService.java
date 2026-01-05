package ma.mundia.msparticipant.service;

import ma.mundia.msparticipant.entity.Participant;
import ma.mundia.msparticipant.repository.ParticipantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipantService {

    private final ParticipantRepository repo;

    public ParticipantService(ParticipantRepository repo) {
        this.repo = repo;
    }

    public Participant save(Participant p) {
        return repo.save(p);
    }

    public List<Participant> findAll() {
        return repo.findAll();
    }

    public Optional<Participant> findById(Long id) {
        return repo.findById(id);
    }

    public Optional<Participant> update(Long id, Participant p) {
        return repo.findById(id).map(existing -> {
            existing.setNom(p.getNom());
            existing.setContact(p.getContact());
            return repo.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
