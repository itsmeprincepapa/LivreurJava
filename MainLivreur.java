
import java.util.Scanner;

public class MainLivreur {

    public static void main(String[] args) {

        GestionPlateforme plateforme = new GestionPlateforme();
        Scanner scanner = new Scanner(System.in);
        int choix;
        int compteurId = 1;

        do {
            System.out.println("      PLATEFORME DE LIVRAISON        ");
            System.out.println("");
            System.out.println("  1. Ajouter un Livreur Salarié       ");
            System.out.println(" 2. Ajouter un Livreur Indépendant   ");
            System.out.println(" 3. Afficher les livreurs             ");
            System.out.println(" 4. Payer tous les livreurs           ");
            System.out.println("  5. Afficher le total des gains       ");
            System.out.println(" 6. Quitter                           ");
            System.out.println("══════════════════════════════════════");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("\n--- Ajouter un Livreur Salarié ---");
                    System.out.print("Nom                   : ");
                    String nomS = scanner.nextLine();
                    System.out.print("Nombre de livraisons  : ");
                    int nbLivS = scanner.nextInt();
                    System.out.print("Salaire fixe (FCFA)   : ");
                    double salaire = scanner.nextDouble();
                    System.out.print("Prime par livraison   : ");
                    double prime = scanner.nextDouble();
                    scanner.nextLine();
                    plateforme.ajouterLivreur(
                            new LivreurSalarie(compteurId++, nomS, nbLivS, salaire, prime)
                    );
                    break;

                case 2:
                    System.out.println("\n--- Ajouter un Livreur Indépendant ---");
                    System.out.print("Nom                        : ");
                    String nomI = scanner.nextLine();
                    System.out.print("Nombre de livraisons       : ");
                    int nbLivI = scanner.nextInt();
                    System.out.print("Commission par livraison    : ");
                    double commission = scanner.nextDouble();
                    scanner.nextLine();
                    plateforme.ajouterLivreur(
                            new LivreurIndependant(compteurId++, nomI, nbLivI, commission)
                    );
                    break;

                case 3:
                    plateforme.afficherLivreurs();
                    break;

                case 4:
                    plateforme.payerTous();
                    break;

                case 5:
                    System.out.println("\n========== Total des gains ==========");
                    System.out.printf("Total : %.2f FCFA%n",
                            plateforme.calculerTotalGains());
                    System.out.println("=====================================");
                    break;

                case 6:
                    System.out.println("\nAu revoir ! À bientôt.");
                    break;

                default:
                    System.out.println("⚠ Choix invalide. Entrez un nombre entre 1 et 6.");
            }

        } while (choix != 6);

        scanner.close();
    }

}
