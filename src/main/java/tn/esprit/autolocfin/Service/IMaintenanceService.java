package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Maintenance;

import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouterMaintenance(Maintenance Maintenance);

    void supprimerMaintenance(Long idMaintenance);

    Maintenance modifierMaintenance(Maintenance Maintenance);

    List<Maintenance> afficherListe();

    Maintenance MaintenanceparId(Long idMaintenance);

    List<Maintenance> ajouterListe(List<Maintenance> Maintenances);
}
