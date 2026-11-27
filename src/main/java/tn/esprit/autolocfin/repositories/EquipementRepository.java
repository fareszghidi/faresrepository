package tn.esprit.autolocfin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocfin.Entities.Equipement;

@Repository
public interface EquipementRepository extends JpaRepository<Equipement,Long> {

}
