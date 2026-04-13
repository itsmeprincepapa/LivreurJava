
public abstract class Livreur implements Payable {

    protected int id;
    protected String nom;
    protected int nombreLivraisons;

    public Livreur(int id, String nom, int nombreLivraisons) {
        this.id = id;
        this.nom = nom;
        this.nombreLivraisons = nombreLivraisons;
    }

    public abstract double calculerGain();

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getNombreLivraisons() {
        return nombreLivraisons;
    }

    @Override
    public String toString() {
        return "[ID: " + id + "] " + nom
                + " | Livraisons: " + nombreLivraisons
                + " | Gain: " + calculerGain() + " FCFA";
    }

}
