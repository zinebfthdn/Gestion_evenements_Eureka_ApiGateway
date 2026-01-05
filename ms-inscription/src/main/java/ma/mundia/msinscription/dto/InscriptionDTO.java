package ma.mundia.msinscription.dto;

import lombok.Data;

@Data
public class InscriptionDTO {
    private Long id;
    private Long evenementId;
    private String titreEvenement;
    private Long participantId;
    private String nomParticipant;

    // Constructeur vide
    public InscriptionDTO() {}

    // Constructeur complet
    public InscriptionDTO(Long id, Long evenementId, String titreEvenement, Long participantId, String nomParticipant) {
        this.id = id;
        this.evenementId = evenementId;
        this.titreEvenement = titreEvenement;
        this.participantId = participantId;
        this.nomParticipant = nomParticipant;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEvenementId() { return evenementId; }
    public void setEvenementId(Long evenementId) { this.evenementId = evenementId; }

    public String getTitreEvenement() { return titreEvenement; }
    public void setTitreEvenement(String titreEvenement) { this.titreEvenement = titreEvenement; }

    public Long getParticipantId() { return participantId; }
    public void setParticipantId(Long participantId) { this.participantId = participantId; }

    public String getNomParticipant() { return nomParticipant; }
    public void setNomParticipant(String nomParticipant) { this.nomParticipant = nomParticipant; }
}
