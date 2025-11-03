package net.naour.tpgraphqlg2.dtos;

import net.naour.tpgraphqlg2.enums.Genre;
import net.naour.tpgraphqlg2.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;


public record EtudiantDto
        (
                String nom,
                String prenom,
                Genre genre,
                Long centreId
        )
{
}
