package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule Vehicule);

    void supprimerVehicule(Long idVehicule);

    Vehicule modifierVehicule(Vehicule Vehicule);

    List<Vehicule> afficherListe();

    Vehicule VehiculeparId(Long idVehicule);

    List<Vehicule> ajouterListe(List<Vehicule> Vehicules);
}
