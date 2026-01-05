package ma.mundia.msparticipant.mapper;

import ma.mundia.msparticipant.dto.ParticipantDTO;
import ma.mundia.msparticipant.entity.Participant;
import org.springframework.stereotype.Component;

@Component
public class ParticipantMapper {

    public ParticipantDTO toDTO(Participant p) {
        ParticipantDTO dto = new ParticipantDTO();
        dto.setId(p.getId());
        dto.setNom(p.getNom());
        dto.setContact(p.getContact());
        return dto;
    }

    public Participant toEntity(ParticipantDTO dto) {
        Participant p = new Participant();
        p.setId(dto.getId());
        p.setNom(dto.getNom());
        p.setContact(dto.getContact());
        return p;
    }
}
