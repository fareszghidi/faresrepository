package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Agence;

import java.util.List;

public interface IAgenceService {
    Agence ajouterAgence(Agence Agence);

    void supprimerAgence(Long idAgence);

    Agence modifierAgence(Agence Agence);

    List<Agence> afficherListe();

    Agence AgenceparId(Long idAgence);

    List<Agence> ajouterListe(List<Agence> Agences);
}
