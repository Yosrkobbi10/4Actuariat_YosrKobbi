package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.CreateProjetDetailleRequest;
import tn.esprit.backend.dto.IdReference;
import tn.esprit.backend.dto.UpdateProjetDetailleRequest;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody CreateProjetDetailleRequest request) {
        ProjetDetaille detaille = new ProjetDetaille();
        detaille.setDescription(request.description());
        detaille.setTechnologie(request.technologie());
        detaille.setCoutProvisoire(request.coutProvisoire());
        detaille.setDateDebut(request.dateDebut());
        detaille.setProjet(toProjet(request.projet()));
        return projetDetailleService.addProjetDetaille(detaille);
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody UpdateProjetDetailleRequest request) {
        ProjetDetaille detaille = new ProjetDetaille();
        detaille.setId(request.id());
        detaille.setDescription(request.description());
        detaille.setTechnologie(request.technologie());
        detaille.setCoutProvisoire(request.coutProvisoire());
        detaille.setDateDebut(request.dateDebut());
        detaille.setProjet(toProjet(request.projet()));
        return projetDetailleService.updateProjetDetaille(detaille);
    }

    private Projet toProjet(IdReference reference) {
        if (reference == null || reference.id() == null) {
            return null;
        }

        Projet projet = new Projet();
        projet.setId(reference.id());
        return projet;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
