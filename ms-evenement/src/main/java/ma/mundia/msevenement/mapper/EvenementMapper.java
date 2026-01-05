package ma.mundia.msevenement.mapper;

import ma.mundia.msevenement.dto.EvenementDTO;
import ma.mundia.msevenement.entity.Evenement;
import org.springframework.stereotype.Component;

@Component
public class EvenementMapper {

    public EvenementDTO toDTO(Evenement e) {
        EvenementDTO dto = new EvenementDTO();
        dto.setId(e.getId());
        dto.setTitre(e.getTitre());
        dto.setLieu(e.getLieu());
        dto.setDate(e.getDate());
        return dto;
    }

    public Evenement toEntity(EvenementDTO dto) {
        Evenement e = new Evenement();
        e.setId(dto.getId());
        e.setTitre(dto.getTitre());
        e.setLieu(dto.getLieu());
        e.setDate(dto.getDate());
        return e;
    }
}
