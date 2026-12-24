package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.CreateEquipeRequest;
import tn.esprit.backend.dto.IdReference;
import tn.esprit.backend.dto.UpdateEquipeRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public Equipe addEquipe(@RequestBody CreateEquipeRequest request) {
        Equipe equipe = new Equipe();
        equipe.setNom(request.nom());
        equipe.setSpecialite(request.specialite());
        equipe.setEntreprise(toEntreprise(request.entreprise()));
        return equipeService.addEquipe(equipe);
    }

    @PutMapping("/update")
    public Equipe updateEquipe(@RequestBody UpdateEquipeRequest request) {
        Equipe equipe = new Equipe();
        equipe.setId(request.id());
        equipe.setNom(request.nom());
        equipe.setSpecialite(request.specialite());
        equipe.setEntreprise(toEntreprise(request.entreprise()));
        return equipeService.updateEquipe(equipe);
    }

    private Entreprise toEntreprise(IdReference reference) {
        if (reference == null || reference.id() == null) {
            return null;
        }

        Entreprise entreprise = new Entreprise();
        entreprise.setId(reference.id());
        return entreprise;
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public Equipe getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @GetMapping("/all")
    public List<Equipe> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<Equipe> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId);
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public Equipe assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public Equipe assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId);
    }
}
