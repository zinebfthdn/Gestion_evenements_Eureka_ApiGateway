package ma.mundia.msevenement.dto;

import java.time.LocalDate;

public class EvenementDTO {

    private Long id;
    private String titre;
    private String lieu;
    private LocalDate date;

    public EvenementDTO() {}

    public EvenementDTO(Long id, String titre, String lieu, LocalDate date) {
        this.id = id;
        this.titre = titre;
        this.lieu = lieu;
        this.date = date;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitre() { return titre; }
    public String getLieu() { return lieu; }
    public LocalDate getDate() { return date; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    public void setDate(LocalDate date) { this.date = date; }
}
