package net.naour.tpgraphqlg2.controllers;


import net.naour.tpgraphqlg2.dtos.EtudiantDto;
import net.naour.tpgraphqlg2.model.Etudiant;
import net.naour.tpgraphqlg2.repoitories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EtudiantController {
    @Autowired
    private EtudiantRepository etudiantRepository;

    @QueryMapping
    public List<Etudiant> listEtudiants() {
        return etudiantRepository.findAll();
    }

    @QueryMapping
    public Etudiant getEtudiantById(@Argument Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDto etudiant){
        Etudiant et=new Etudiant();
        et.setNom(etudiant.nom());
        et.setPrenom(etudiant.prenom());
        et.setGenre(etudiant.genre());
        return etudiantRepository.save(et);
    }
    @MutationMapping
    public Etudiant updateEtudiant(@Argument Long id,@Argument EtudiantDto etudiant){
        Etudiant et=null;
        if( etudiantRepository.findById(id).isPresent()) {
            et = etudiantRepository.findById(id).get();
            et.setNom(etudiant.nom());
            et.setPrenom(etudiant.prenom());
            et.setGenre(etudiant.genre());
            return etudiantRepository.save(et);
        }
        return et;
    }
    @MutationMapping
    public String deleteEtudiant(@Argument Long id){
        Etudiant et;
        if(etudiantRepository.findById(id).isPresent())
        {
            etudiantRepository.deleteById(id);
            return String.format("L'étudiant %s bien supprimé ",id);}
        else return String.format("L'étudiant %s n'exite pas ",id);
    }


}
