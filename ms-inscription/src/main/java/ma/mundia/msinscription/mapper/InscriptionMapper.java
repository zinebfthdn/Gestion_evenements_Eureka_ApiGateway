package ma.mundia.msinscription.mapper;

import ma.mundia.msinscription.dto.InscriptionDTO;
import ma.mundia.msinscription.entity.Inscription;
import org.springframework.stereotype.Component;

@Component
public class InscriptionMapper {

    public InscriptionDTO toDTO(Inscription i) {
        InscriptionDTO dto = new InscriptionDTO();
        dto.setId(i.getId());
        dto.setEvenementId(i.getEvenementId());
        dto.setParticipantId(i.getParticipantId());
        return dto;
    }

    public Inscription toEntity(InscriptionDTO dto) {
        Inscription i = new Inscription();
        i.setId(dto.getId());
        i.setEvenementId(dto.getEvenementId());
        i.setParticipantId(dto.getParticipantId());
        return i;
    }
}
