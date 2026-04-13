
public class LivreurSalarie extends Livreur implements Payable {

    private double salaireFixe;
    private double primeParLivraison;

    public LivreurSalarie(int id, String nom, int nombreLivraisons,
            double salaireFixe, double primeParLivraison) {
        super(id, nom, nombreLivraisons);
        this.salaireFixe = salaireFixe;
        this.primeParLivraison = primeParLivraison;
    }

    @Override
    public double calculerGain() {
        return salaireFixe + (primeParLivraison * nombreLivraisons);
    }

    @Override
    public void payer() {
        System.out.println("Paiement de " + nom
                + " (Salarié) : " + calculerGain() + " FCFA");
    }

    @Override
    public String toString() {
        return "[SALARIÉ]  " + super.toString()
                + " | Salaire fixe: " + salaireFixe
                + " | Prime/liv: " + primeParLivraison;
    }
}
