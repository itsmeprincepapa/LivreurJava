
public class LivreurIndependant extends Livreur implements Payable {

    private double commissionParLivraison;

    public LivreurIndependant(int id, String nom, int nombreLivraisons,
            double commissionParLivraison) {
        super(id, nom, nombreLivraisons);
        this.commissionParLivraison = commissionParLivraison;
    }

    @Override
    public double calculerGain() {
        return commissionParLivraison * nombreLivraisons;
    }

    @Override
    public void payer() {
        System.out.println("Paiement de " + nom
                + " (Indépendant) : " + calculerGain() + " FCFA");
    }

    @Override
    public String toString() {
        return "[INDÉPENDANT] " + super.toString()
                + " | Commission/liv: " + commissionParLivraison;
    }
}
