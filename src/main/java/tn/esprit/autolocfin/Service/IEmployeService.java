package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Employe;

import java.util.List;

public interface IEmployeService {
    Employe ajouterEmploye(Employe Employe);

    void supprimerEmploye(Long idEmploye);

    Employe modifierEmploye(Employe Employe);

    List<Employe> afficherListe();

    Employe EmployeparId(Long idEmploye);

    List<Employe> ajouterListe(List<Employe> Employes);
}
