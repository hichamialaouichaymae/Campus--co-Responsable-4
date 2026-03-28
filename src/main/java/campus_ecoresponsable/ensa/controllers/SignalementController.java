package campus_ecoresponsable.ensa.controllers;

import campus_ecoresponsable.ensa.models.*;
import campus_ecoresponsable.ensa.repositories.*;
import campus_ecoresponsable.ensa.services.EmailService; // Vérifie bien le "s" à la fin
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/signalements")
@CrossOrigin("*")
public class SignalementController {

    @Autowired private SignalementRepository signalementRepository;
    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private LieuRepository lieuRepository;
    @Autowired private EmailService emailService; // Ajoute cette ligne
    @GetMapping
    public List<Signalement> obtenirTousLesSignalements() {
        return signalementRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> creer(@RequestBody Map<String, Object> payload) {
        try {
            // 1. Extraction sécurisée
            String apogee = (String) payload.get("numApogee");
            Object lieuIdRaw = payload.get("lieuId");
            String type = (String) payload.get("typeProbleme");
            String desc = (String) payload.get("description");
            String emailSaisi = (String) payload.get("email");

            if (apogee == null || lieuIdRaw == null || type == null) {
                return ResponseEntity.badRequest().body("Données incomplètes.");
            }

            Long lieuId = Long.valueOf(lieuIdRaw.toString());

            // 2. Recherche des entités
            Optional<Etudiant> eOpt = etudiantRepository.findById(apogee);
            Optional<Lieu> lOpt = lieuRepository.findById(lieuId);

            if (eOpt.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Étudiant inexistant.");
            if (lOpt.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Lieu inconnu.");

            Etudiant etudiant = eOpt.get();
            if (emailSaisi != null && !emailSaisi.isEmpty()) {
                etudiant.setEmail(emailSaisi);
                etudiantRepository.save(etudiant); // On met à jour l'étudiant dans PostgreSQL
            }
            Lieu lieu = lOpt.get();


            // 3. Création du signalement
            Signalement s = new Signalement();
            s.setEtudiant(etudiant);
            s.setLieu(lieu);
            s.setTypeProbleme(type);
            s.setDescription(desc);
            s.setStatut("NOUVEAU");
            s.setDate(LocalDateTime.now());

            Signalement saved = signalementRepository.save(s);

            // 4. LOGIQUE IA FORTE (Calcul d'impact et conseils précis)
            // Utilisation de getNomComplet() car c'est le nom dans ton modèle Etudiant
            String suggestion = genererSuggestionIA(type, lieu.getNom(), etudiant.getNomComplet());

            return ResponseEntity.ok(Map.of(
                    "signalement", saved,
                    "suggestionIA", suggestion,
                    "status", "SUCCESS"
            ));

        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body("Erreur : " + ex.getMessage());
        }
    }

    /**
     * Moteur de suggestion IA : Analyse contextuelle et calcul d'impact
     */
    private String genererSuggestionIA(String type, String lieu, String nom_complet) {
        String intro = "Bonjour " + nom_complet + ", l'IA Eco-ENSA a analysé votre signalement au " + lieu + " : ";

        return switch (type.toUpperCase()) {
            case "PLOMBERIE" ->
                    intro + "Une fuite d'eau non traitée peut gaspiller 150L d'eau par jour. Merci d'aider l'ENSA à préserver cette ressource.";

            case "ELECTRICITE" ->
                    intro + "Risque de surconsommation ou de court-circuit. L'équipe technique interviendra pour sécuriser le réseau du bloc.";

            case "DECHETS" ->
                    intro + "Le tri de ces déchets permettra d'économiser 2kg de CO2. Bravo pour votre vigilance citoyenne !";

            case "CLIMATISATION" ->
                    intro + "Une clim mal réglée consomme 30% d'énergie en plus. Nous allons optimiser la température pour le confort et l'écologie.";

            case "RESEAU" ->
                    intro + "Un problème de connexion impacte le travail numérique. Le service DSI va vérifier les bornes Wi-Fi de cette zone.";

            case "SECURITE" ->
                    intro + "Votre signalement concernant la sécurité est prioritaire. Un agent de contrôle va vérifier le périmètre du " + lieu + ".";

            default ->
                    intro + "Merci pour votre vigilance, vous aidez l'ENSA Beni Mellal à rester un campus moderne et durable.";
        };
    }

    @PutMapping("/{id}/statut")
    public ResponseEntity<?> modifierStatut(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return signalementRepository.findById(id).map(sig -> {
            String nouveauStatut = body.get("statut");
            if (nouveauStatut != null) {
                sig.setStatut(nouveauStatut.toUpperCase().trim());
                signalementRepository.save(sig);

                // APPEL DE LA MÉTHODE AVEC LES BONS PARAMÈTRES
                if (sig.getEtudiant() != null && sig.getEtudiant().getEmail() != null) {
                    emailService.envoyerNotificationStatut(
                            sig.getEtudiant().getEmail(),
                            sig.getEtudiant().getNomComplet(),
                            sig.getTypeProbleme(),
                            sig.getStatut()
                    );
                }

                return ResponseEntity.ok(Map.of("message", "Statut mis à jour et mail envoyé"));
            }
            return ResponseEntity.badRequest().body("Statut manquant");
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimer(@PathVariable Long id) {
        return signalementRepository.findById(id).map(sig -> {
            signalementRepository.delete(sig);
            return ResponseEntity.ok(Map.of("message", "Signalement supprimé avec succès"));
        }).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}/commentaire")
    public ResponseEntity<?> updateCommentaire(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return signalementRepository.findById(id).map(sig -> {
            String nouveauCommentaire = body.get("commentaire");
            sig.setCommentaireAdmin(nouveauCommentaire);
            signalementRepository.save(sig); // On force l'enregistrement
            return ResponseEntity.ok(sig);
        }).orElse(ResponseEntity.notFound().build());
    }
}