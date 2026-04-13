import java.util.ArrayList;
import java.util.List;

public class GestionPlateforme {

    private List<Livreur> listeLivreurs = new ArrayList<>();

    public void ajouterLivreur(Livreur l) {
        listeLivreurs.add(l);
        System.out.println("✔ " + l.getNom() + " ajouté avec succès.");
    }

    public void afficherLivreurs() {
        if (listeLivreurs.isEmpty()) {
            System.out.println("Aucun livreur enregistré.");
            return;
        }
        System.out.println("\n========== Liste des livreurs ==========");
        for (Livreur l : listeLivreurs) {
            System.out.println(l);
        }
        System.out.println("========================================");
    }

    public void payerTous() {
        if (listeLivreurs.isEmpty()) {
            System.out.println("Aucun livreur à payer.");
            return;
        }
        System.out.println("\n========== Paiement en cours ==========");
        for (Livreur l : listeLivreurs) {
            l.payer();
        }
        System.out.println("========================================");
    }

    public double calculerTotalGains() {
        double total = 0;
        for (Livreur l : listeLivreurs) {
            total += l.calculerGain();
        }
        return total;
    }
}
