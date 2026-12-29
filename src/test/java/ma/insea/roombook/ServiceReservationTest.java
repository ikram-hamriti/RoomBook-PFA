package ma.insea.roombook;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ServiceReservationTest {
    private Reservation reservation(Salle salle, int n, int start, int end) {
        return new Reservation(salle, "Etudiant", n,
            LocalDateTime.of(2026, 12, 30, start, 0),
            LocalDateTime.of(2026, 12, 30, end, 0));
    }
    @Test void accepteReservationValide() {
        var service = new ServiceReservation();
        service.reserver(reservation(new Salle(1, "Salle A", 30), 20, 10, 12));
        assertEquals(1, service.getReservations().size());
    }
    @Test void refuseDepassementCapacite() {
        var service = new ServiceReservation();
        assertThrows(ReservationRefuseeException.class,
            () -> service.reserver(reservation(new Salle(1, "Salle A", 30), 40, 10, 12)));
    }
    @Test void refuseChevauchementMemeSalle() {
        var service = new ServiceReservation();
        var salle = new Salle(1, "Salle A", 30);
        service.reserver(reservation(salle, 10, 10, 12));
        assertThrows(ReservationRefuseeException.class,
            () -> service.reserver(reservation(salle, 10, 11, 13)));
    }
    @Test void accepteCreneauxSuccessifs() {
        var service = new ServiceReservation();
        var salle = new Salle(1, "Salle A", 30);
        service.reserver(reservation(salle, 10, 10, 12));
        service.reserver(reservation(salle, 10, 12, 14));
        assertEquals(2, service.getReservations().size());
    }
}
