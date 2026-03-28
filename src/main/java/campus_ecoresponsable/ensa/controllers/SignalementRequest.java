package campus_ecoresponsable.ensa.controllers;

public class SignalementRequest {
    private String numApogee;
    private Long lieuId;
    private String email;
    private String typeProbleme; // Doit correspondre au nom dans le formulaire JS
    private String description;

    // Getters
    public String getNumApogee() { return numApogee; }
    public Long getLieuId() { return lieuId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTypeProbleme() { return typeProbleme; }
    public String getDescription() { return description; }

    // Setters
    public void setNumApogee(String numApogee) { this.numApogee = numApogee; }
    public void setLieuId(Long lieuId) { this.lieuId = lieuId; }
    public void setTypeProbleme(String typeProbleme) { this.typeProbleme = typeProbleme; }
    public void setDescription(String description) { this.description = description; }
}