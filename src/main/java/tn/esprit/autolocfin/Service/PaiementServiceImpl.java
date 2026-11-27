package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Paiement;
import tn.esprit.autolocfin.repositories.PaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService{

    private final PaiementRepository rrep;

    @Override
    public Paiement ajouterPaiement(Paiement Paiement) {
        return rrep.save(Paiement);
    }

    @Override
    public void supprimerPaiement(Long idPaiement) {
        rrep.deleteById(idPaiement);
    }

    @Override
    public Paiement modifierPaiement(Paiement Paiement) {
        return rrep.save(Paiement);
    }

    @Override
    public List<Paiement> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Paiement PaiementparId(Long idPaiement) {
        return rrep.findById(idPaiement).orElse(null);
    }

    @Override
    public List<Paiement> ajouterListe(List<Paiement> Paiements) {
        return rrep.saveAll(Paiements);
    }
}
