package sn.edu.ept.milia.ScolariteApi.services;


import jakarta.validation.constraints.Null;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.ScolariteApi.dto.EtudiantSimple;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiant() {
        return etudiantRepository.findAll();
    }

    public List<EtudiantSimple> search(String txt){
        List<Etudiant> etudiants = txt== null || txt.isBlank() ? getAllEtudiant() : etudiantRepository.search(txt);

        return etudiants.stream()
                .map(EtudiantSimple::from)
                .toList();
    }

    public Optional<Etudiant> findById(Integer id) {
        return etudiantRepository.findById(id);
    }

    public void ajoutEtudiant(Etudiant e){
        etudiantRepository.save(e);
    }

    public void updateEtudiant(Etudiant e){
        etudiantRepository.save(e);
    }

    public void deleteEtudiant(Integer id){
        etudiantRepository.deleteById(id);
    }

}


