package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Paiement;

import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement Paiement);

    void supprimerPaiement(Long idPaiement);

    Paiement modifierPaiement(Paiement Paiement);

    List<Paiement> afficherListe();

    Paiement PaiementparId(Long idPaiement);

    List<Paiement> ajouterListe(List<Paiement> Paiements);
}
