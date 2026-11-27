package tn.esprit.autolocfin.Service;

import tn.esprit.autolocfin.Entities.Contrat;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;

import java.time.LocalDate;
import java.util.List;

public interface IResevationService {
    Reservation ajouterReservation(Reservation reservation);

    void supprimerReservation(Long idReservation);

    Reservation modifierReservation(Reservation reservation);

    List<Reservation> afficherListe();

    Reservation reservationparId(Long idReservation);

    List<Reservation> ajouterListe(List<Reservation> reservations);

    Reservation selectRByDB(LocalDate date);

    List<Reservation> selectByFinEtStatus(LocalDate debut,
                                          LocalDate fin,
                                          statutReservation s);

    Contrat ajouterContrat(Contrat c, LocalDate debut);
}
