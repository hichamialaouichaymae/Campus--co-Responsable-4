package campus_ecoresponsable.ensa.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "signalements")
public class Signalement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typeProbleme;
    private String description;
    private String statut = "NOUVEAU"; // Valeur par défaut (Task #20)

    @Column(name = "date_signalement")
    private LocalDateTime date;

    @ManyToOne
    @JoinColumn(name = "etudiant_apogee")
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "lieu_id")
    private Lieu lieu;
    private String commentaireAdmin;

    // IMPORTANT : Correction de l'erreur setDate
    public void setDate(LocalDateTime date) { this.date = date; }
    public LocalDateTime getDate() { return date; }

    // Getters et Setters restants
    public Long getId() { return id; }
    public String getTypeProbleme() { return typeProbleme; }
    public void setTypeProbleme(String t) { this.typeProbleme = t; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public String getStatut() { return statut; }
    public void setStatut(String s) { this.statut = s; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant e) { this.etudiant = e; }
    public Lieu getLieu() { return lieu; }
    public void setLieu(Lieu l) { this.lieu = l; }
    public String getCommentaireAdmin() { return commentaireAdmin; }
    public void setCommentaireAdmin(String commentaireAdmin) { this.commentaireAdmin = commentaireAdmin; }
}