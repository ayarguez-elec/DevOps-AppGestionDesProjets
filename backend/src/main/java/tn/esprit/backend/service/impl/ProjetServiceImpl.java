package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    ProjetRepository projetRepository;

    @Override
    public Projet addProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public Projet updateProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }

    @Override
    public Projet getProjetById(Long id) {
        return projetRepository.findById(id).orElse(null);
    }

    @Override
    public List<Projet> getAllProjets() {
        return projetRepository.findAll();
    }

    public void bugDemo(String name) {
        String s = null;
        System.out.println(s.length());   // NullPointerException : déréférencement de null

        name.toUpperCase();               // valeur de retour ignorée

        int a = 1;
        a = a;                            // affectation sur soi-même

        if (a == a) {                     // sous-expressions identiques
            System.out.println("toujours vrai");
        }

        String x = new String("abc");
        if (x == "abc") {                 // comparaison de String avec ==
            System.out.println("égal");
        }
    }
}
