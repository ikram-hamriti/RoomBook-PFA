package ma.insea.roombook;

import java.util.ArrayList;
import java.util.List;

public class ServiceReservation {
    private final List<Reservation> reservations = new ArrayList<>();

    public void reserver(Reservation nouvelle) {
        if (nouvelle == null || nouvelle.getSalle() == null ||
            nouvelle.getDebut() == null || nouvelle.getFin() == null)
            throw new ReservationRefuseeException("Reservation incomplete.");
        if (nouvelle.getParticipants() <= 0)
            throw new ReservationRefuseeException("Le nombre de participants doit etre positif.");
        if (nouvelle.getParticipants() > nouvelle.getSalle().getCapacite())
            throw new ReservationRefuseeException("Capacite de salle depassee.");
        if (!nouvelle.getDebut().isBefore(nouvelle.getFin()))
            throw new ReservationRefuseeException("Date de reservation invalide.");

        for (Reservation ancienne : reservations) {
            boolean memeSalle = ancienne.getSalle().getId() == nouvelle.getSalle().getId();
            boolean chevauchement = nouvelle.getDebut().isBefore(ancienne.getFin())
                    && nouvelle.getFin().isAfter(ancienne.getDebut());
            if (memeSalle && chevauchement)
                throw new ReservationRefuseeException("Cette salle est deja reservee.");
        }
        reservations.add(nouvelle);
    }
    public List<Reservation> getReservations() { return new ArrayList<>(reservations); }
}
