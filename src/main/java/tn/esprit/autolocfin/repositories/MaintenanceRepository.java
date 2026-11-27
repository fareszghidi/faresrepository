package tn.esprit.autolocfin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocfin.Entities.Maintenance;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance,Long> {

}
