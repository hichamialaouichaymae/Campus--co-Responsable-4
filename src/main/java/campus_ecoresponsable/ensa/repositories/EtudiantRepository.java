package campus_ecoresponsable.ensa.repositories;

import campus_ecoresponsable.ensa.models.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, String> {

    // Cette méthode permettra de vérifier si un étudiant existe par son n° d'Apogée
    // Utile lors de la soumission d'un nouveau signalement
    Optional<Etudiant> findByNumApogee(String numApogee);
}
