package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Contrat;

import java.time.LocalDate;
import java.util.List;

public interface IContratService {
    Contrat ajouterContrat(Contrat Contrat);

    void supprimerContrat(Long idContrat);

    Contrat modifierContrat(Contrat Contrat);

    List<Contrat> afficherListe();

    Contrat ContratparId(Long idContrat);

    List<Contrat> ajouterListe(List<Contrat> Contrats);
    Contrat ajoutContrat (Contrat c, LocalDate debut);

}
