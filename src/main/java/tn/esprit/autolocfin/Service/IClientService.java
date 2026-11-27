package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Client;

import java.util.List;

public interface IClientService {
    Client ajouterClient(Client Client);

    void supprimerClient(Long idClient);

    Client modifierClient(Client Client);

    List<Client> afficherListe();

    Client ClientparId(Long idClient);

    List<Client> ajouterListe(List<Client> Clients);
}
