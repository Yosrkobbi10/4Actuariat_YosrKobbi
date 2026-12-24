package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.CreateEntrepriseRequest;
import tn.esprit.backend.dto.UpdateEntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public Entreprise addEntreprise(@RequestBody CreateEntrepriseRequest request) {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom(request.nom());
        entreprise.setAdresse(request.adresse());
        return entrepriseService.addEntreprise(entreprise);
    }

    @PutMapping("/update")
    public Entreprise updateEntreprise(@RequestBody UpdateEntrepriseRequest request) {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(request.id());
        entreprise.setNom(request.nom());
        entreprise.setAdresse(request.adresse());
        return entrepriseService.updateEntreprise(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
