package tn.esprit.autolocfin.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocfin.Entities.Reservation;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.Service.IResevationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
public class ReservationController {
    private final IResevationService ires;

    @PostMapping("/addRes")
    Reservation ajouterReservation(@RequestBody Reservation reservation){
        return ires.ajouterReservation(reservation);
    }
    @DeleteMapping("/DeleteRes/{idReservation}")
        void supprimerReservation(@PathVariable Long idReservation){
        ires.supprimerReservation(idReservation);
    }
    @PutMapping("/UpdateRes")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return ires.modifierReservation(reservation);
    }

    @PostMapping("/addListRes")
    public List<Reservation> ajouterListe(@RequestBody List<Reservation> reservations) {
        return ires.ajouterListe(reservations);
    }

    @GetMapping("/getAllRes")
    public List<Reservation> afficherListe() {
        return ires.afficherListe();
    }
    @GetMapping("/getRes/{idReservation}")
    public Reservation reservationparId(@PathVariable Long idReservation) {
        return ires.reservationparId(idReservation);
    }
    @GetMapping("/searchByDate/{date}")
    Reservation selectRByDB (@PathVariable LocalDate date){
        return ires.selectRByDB(date);
    }
    @GetMapping("/{debut}/{fin}/{s}")
    List<Reservation> selectByFinEtStatus(LocalDate debut, LocalDate fin, statutReservation s){
        return ires.selectByFinEtStatus(debut, fin, s);
    }
}
