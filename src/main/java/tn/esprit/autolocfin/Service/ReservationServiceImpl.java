package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Contrat;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.repositories.ContratRepository;
import tn.esprit.autolocfin.repositories.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IResevationService{

    private final ReservationRepository rrep;
    private final ContratRepository crep;

    @Override
    public Reservation ajouterReservation(Reservation reservation) {
        return rrep.save(reservation);
    }

    @Override
    public void supprimerReservation(Long idReservation) {
         rrep.deleteById(idReservation);
    }

    @Override
    public Reservation modifierReservation(Reservation reservation) {
        return rrep.save(reservation);
    }

    @Override
    public List<Reservation> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Reservation reservationparId(Long idReservation) {
        return rrep.findById(idReservation).orElse(null);
    }

    @Override
    public List<Reservation> ajouterListe(List<Reservation> reservations) {
        return rrep.saveAll(reservations);
    }

    @Override
    public Reservation selectRByDB(LocalDate date) {
        return rrep.findByDateDebutGreaterThan(date);
    }

    @Override
    public List<Reservation> selectByFinEtStatus(LocalDate debut, LocalDate fin, statutReservation s) {
        return rrep.findByDateFinBetweenAndStatut(debut, fin, s);

    }
    @Override
    public Contrat ajouterContrat(Contrat c, LocalDate debut){
        Contrat ct = crep.save(c);
        Reservation res = rrep.findByDateDebut(debut);
        ct.setReservation(res);
        crep.save(c);
        return ct;
    }

}
