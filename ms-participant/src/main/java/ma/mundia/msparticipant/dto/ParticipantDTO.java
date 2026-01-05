package ma.mundia.msparticipant.dto;

public class ParticipantDTO {

    private Long id;
    private String nom;
    private String contact;

    // Constructeurs
    public ParticipantDTO() {}

    public ParticipantDTO(Long id, String nom, String contact) {
        this.id = id;
        this.nom = nom;
        this.contact = contact;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
