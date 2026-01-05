package ma.mundia.msevenement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Evenement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String lieu;
    private LocalDate date;

    // Constructeurs
    public Evenement() {}

    public Evenement(Long id, String titre, String lieu, LocalDate date) {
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
