package ma.mundia.msinscription.entity;

import jakarta.persistence.*;

@Entity
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long evenementId;
    private Long participantId;

    // Constructeurs
    public Inscription() {}

    public Inscription(Long id, Long evenementId, Long participantId) {
        this.id = id;
        this.evenementId = evenementId;
        this.participantId = participantId;
    }

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEvenementId() { return evenementId; }
    public void setEvenementId(Long evenementId) { this.evenementId = evenementId; }

    public Long getParticipantId() { return participantId; }
    public void setParticipantId(Long participantId) { this.participantId = participantId; }
}
