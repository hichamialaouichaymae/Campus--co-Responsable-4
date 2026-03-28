package campus_ecoresponsable.ensa.repositories;

import campus_ecoresponsable.ensa.models.Signalement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SignalementRepository extends JpaRepository<Signalement, Long> {

    // Optionnel : Si vous voulez trouver les signalements d'un étudiant spécifique par son n° Apogée
    List<Signalement> findByEtudiantNumApogee(String numApogee);

    // Optionnel : Si vous voulez filtrer les signalements par lieu
    List<Signalement> findByLieuId(Long lieuId);
}
