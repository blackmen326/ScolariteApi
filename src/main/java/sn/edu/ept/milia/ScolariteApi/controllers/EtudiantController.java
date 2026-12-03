package sn.edu.ept.milia.ScolariteApi.controllers;

import io.swagger.v3.oas.annotations.media.Schema;
import jdk.jfr.Name;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.services.EtudiantService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;

    @GetMapping
    public List<Etudiant> getAll(){
        return etudiantService.getAllEtudiant();
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Integer id){
        Optional<Etudiant> response = etudiantService.findById(id);
        if (response.isPresent()){
            return response.get();
        }
        return null;
    }

    @PostMapping("create")
    @ResponseStatus(HttpStatus.CREATED)
    public Etudiant createEtudiant(@RequestBody Etudiant e){
        etudiantService.ajoutEtudiant(e);
        return e;
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public Etudiant updateEtudiant( @RequestBody Etudiant e){
        etudiantService.updateEtudiant(e);
        return e;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean deleteEtudiant(@PathVariable Integer id){
        Optional<Etudiant> existingId = etudiantService.findById(id);
        if (existingId.isPresent()) {
            etudiantService.deleteEtudiant(id);
            System.out.println("Suppression réussie avec success");
            return true;
        }
        else
            return false;
    }



}
