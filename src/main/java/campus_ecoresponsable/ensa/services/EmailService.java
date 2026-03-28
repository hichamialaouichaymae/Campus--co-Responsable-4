package campus_ecoresponsable.ensa.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void envoyerNotificationStatut(String emailDestinataire, String nomEtudiant, String typeAnomalie, String nouveauStatut) {
        SimpleMailMessage message = new SimpleMailMessage();

        // Remplace par ton adresse Gmail
        message.setFrom("votre.projet.ensa@gmail.com");
        message.setTo(emailDestinataire);
        message.setSubject("Mise à jour de votre signalement - ENSA Beni Mellal");

        String contenu = "Bonjour " + nomEtudiant + ",\n\n" +
                "Nous vous informons que le statut de votre signalement concernant le problème de [" + typeAnomalie + "] " +
                "a été mis à jour.\n\n" +
                "Nouveau statut : " + nouveauStatut + "\n\n" +
                "Merci pour votre contribution à l'éco-responsabilité du campus.\n" +
                "L'équipe technique ENSA.";

        message.setText(contenu);

        try {
            mailSender.send(message);
            System.out.println("Email envoyé avec succès à " + emailDestinataire);
        } catch (Exception e) {
            System.err.println("Erreur d'envoi de l'email : " + e.getMessage());
        }
    }
}