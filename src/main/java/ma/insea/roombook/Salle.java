package ma.insea.roombook;

public class Salle {
    private final int id;
    private final String nom;
    private final int capacite;

    public Salle(int id, String nom, int capacite) {
        if (id <= 0 || nom == null || nom.isBlank() || capacite <= 0)
            throw new IllegalArgumentException("Informations de salle invalides.");
        this.id = id;
        this.nom = nom;
        this.capacite = capacite;
    }
    public int getId() { return id; }
    public String getNom() { return nom; }
    public int getCapacite() { return capacite; }
}
