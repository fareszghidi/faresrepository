package tn.esprit.autolocfin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocfin.Entities.Contrat;

@Repository
public interface ContratRepository extends JpaRepository<Contrat,Long> {

}
