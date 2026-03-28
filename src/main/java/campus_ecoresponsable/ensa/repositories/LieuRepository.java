package campus_ecoresponsable.ensa.repositories;

import campus_ecoresponsable.ensa.models.Lieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LieuRepository extends JpaRepository<Lieu, Long> {

    // 1. Garde celle-ci si elle existe (elle est correcte car 'nom' existe dans l'entité)
    java.util.Optional<Lieu> findByNom(String nom);

    // 2. CORRECTION : Remplace 'findByType' par 'findByDescriptionZone'
    // Car ton entité utilise 'descriptionZone' et non 'type'
    List<Lieu> findByDescriptionZone(String descriptionZone);

    // IMPORTANT : Supprime toute méthode qui contient le mot "Type"
}