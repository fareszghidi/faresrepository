package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement Equipement);

    void supprimerEquipement(Long idEquipement);

    Equipement modifierEquipement(Equipement Equipement);

    List<Equipement> afficherListe();

    Equipement EquipementparId(Long idEquipement);

    List<Equipement> ajouterListe(List<Equipement> Equipements);
}
