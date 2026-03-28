package campus_ecoresponsable.ensa.models;
import jakarta.persistence.*;

@Entity
@Table(name = "lieux")
public class Lieu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom; // Ex: "Bloc A - Salle 04", "Bibliothèque", "Terrain de sport"

    private String descriptionZone; // Ex: "Premier étage", "Zone extérieure"

    public Lieu() {}

    public Lieu(String nom, String descriptionZone) {
        this.nom = nom;
        this.descriptionZone = descriptionZone;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getDescriptionZone() { return descriptionZone; }
    public void setDescriptionZone(String descriptionZone) { this.descriptionZone = descriptionZone; }
}