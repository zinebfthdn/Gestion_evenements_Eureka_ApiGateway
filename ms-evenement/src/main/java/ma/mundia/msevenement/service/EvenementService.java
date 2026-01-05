package ma.mundia.msevenement.service;

import ma.mundia.msevenement.entity.Evenement;
import ma.mundia.msevenement.repository.EvenementRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EvenementService {

    private final EvenementRepository repo;

    public EvenementService(EvenementRepository repo) {
        this.repo = repo;
    }

    public Evenement save(Evenement e) {
        return repo.save(e);
    }

    public List<Evenement> findAll() {
        return repo.findAll();
    }

    public Optional<Evenement> findById(Long id) {
        return repo.findById(id);
    }

    public Optional<Evenement> update(Long id, Evenement e) {
        return repo.findById(id).map(existing -> {
            existing.setTitre(e.getTitre());
            existing.setLieu(e.getLieu());
            existing.setDate(e.getDate());
            return repo.save(existing);
        });
    }

    public boolean delete(Long id) {
        if(repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
