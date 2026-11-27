package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Client;
import tn.esprit.autolocfin.repositories.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService{

    private final ClientRepository rrep; // lien entre repository et fichier .impl

    @Override
    public Client ajouterClient(Client Client) {
        return rrep.save(Client);
    }

    @Override
    public void supprimerClient(Long idClient) {
        rrep.deleteById(idClient);
    }

    @Override
    public Client modifierClient(Client Client) {
        return rrep.save(Client);
    }

    @Override
    public List<Client> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Client ClientparId(Long idClient) {
        return rrep.findById(idClient).orElse(null);
    }

    @Override
    public List<Client> ajouterListe(List<Client> Clients) {
        return rrep.saveAll(Clients);
    }
}
