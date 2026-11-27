package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Employe;
import tn.esprit.autolocfin.repositories.EmployeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService{

    private final EmployeRepository rrep;

    @Override
    public Employe ajouterEmploye(Employe Employe) {
        return rrep.save(Employe);
    }

    @Override
    public void supprimerEmploye(Long idEmploye) {
        rrep.deleteById(idEmploye);
    }

    @Override
    public Employe modifierEmploye(Employe Employe) {
        return rrep.save(Employe);
    }

    @Override
    public List<Employe> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Employe EmployeparId(Long idEmploye) {
        return rrep.findById(idEmploye).orElse(null);
    }

    @Override
    public List<Employe> ajouterListe(List<Employe> Employes) {
        return rrep.saveAll(Employes);
    }
}
