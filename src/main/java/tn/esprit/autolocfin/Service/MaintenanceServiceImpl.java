package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Maintenance;
import tn.esprit.autolocfin.repositories.MaintenanceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService{

    private final MaintenanceRepository rrep;

    @Override
    public Maintenance ajouterMaintenance(Maintenance Maintenance) {
        return rrep.save(Maintenance);
    }

    @Override
    public void supprimerMaintenance(Long idMaintenance) {
        rrep.deleteById(idMaintenance);
    }

    @Override
    public Maintenance modifierMaintenance(Maintenance Maintenance) {
        return rrep.save(Maintenance);
    }

    @Override
    public List<Maintenance> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Maintenance MaintenanceparId(Long idMaintenance) {
        return rrep.findById(idMaintenance).orElse(null);
    }

    @Override
    public List<Maintenance> ajouterListe(List<Maintenance> Maintenances) {
        return rrep.saveAll(Maintenances);
    }
}
