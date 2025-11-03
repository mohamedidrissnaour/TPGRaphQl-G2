package net.naour.tpgraphqlg2.repoitories;

import net.naour.tpgraphqlg2.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface EtudiantRepository extends JpaRepository<Etudiant,Long>
{
}