package campus_ecoresponsable.ensa.controllers;

import campus_ecoresponsable.ensa.models.Lieu;
import campus_ecoresponsable.ensa.repositories.LieuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lieux")
@CrossOrigin("*") // Très important pour autoriser le HTML à lire les données
public class LieuController {

    @Autowired
    private LieuRepository lieuRepository;

    // Cette méthode répond à l'appel fetch('.../api/lieux') du HTML
    @GetMapping
    public List<Lieu> getAllLieux() {
        return lieuRepository.findAll();
    }
}