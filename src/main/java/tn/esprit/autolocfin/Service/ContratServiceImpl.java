package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Contrat;
import tn.esprit.autolocfin.repositories.ContratRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService{

    private final ContratRepository rrep;

    @Override
    public Contrat ajouterContrat(Contrat Contrat) {
        return rrep.save(Contrat);
    }

    @Override
    public void supprimerContrat(Long idContrat) {
        rrep.deleteById(idContrat);
    }

    @Override
    public Contrat modifierContrat(Contrat Contrat) {
        return rrep.save(Contrat);
    }

    @Override
    public List<Contrat> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Contrat ContratparId(Long idContrat) {
        return rrep.findById(idContrat).orElse(null);
    }

    @Override
    public List<Contrat> ajouterListe(List<Contrat> Contrats) {
        return rrep.saveAll(Contrats);
    }

    @Override
    public Contrat ajoutContrat(Contrat c, LocalDate debut) {
        return null;
    }
}
