package tn.esprit.autolocfin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocfin.Entities.Employe;

@Repository
public interface EmployeRepository extends JpaRepository<Employe,Long> {

}
