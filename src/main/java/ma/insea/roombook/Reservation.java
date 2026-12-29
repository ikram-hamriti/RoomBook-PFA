package ma.insea.roombook;

import java.time.LocalDateTime;

public class Reservation {
    private final Salle salle;
    private final String nomUtilisateur;
    private final int participants;
    private final LocalDateTime debut;
    private final LocalDateTime fin;

    public Reservation(Salle salle, String nomUtilisateur, int participants,
                       LocalDateTime debut, LocalDateTime fin) {
        this.salle = salle;
        this.nomUtilisateur = nomUtilisateur;
        this.participants = participants;
        this.debut = debut;
        this.fin = fin;
    }
    public Salle getSalle() { return salle; }
    public String getNomUtilisateur() { return nomUtilisateur; }
    public int getParticipants() { return participants; }
    public LocalDateTime getDebut() { return debut; }
    public LocalDateTime getFin() { return fin; }
}
