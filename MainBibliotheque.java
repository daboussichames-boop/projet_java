package bibliotheque;
import java.util.Scanner;
public class MainBibliotheque {
    public static void main(String[] args) {

        Lecteur l1 = new Lecteur();
        Lecteur l2 = new Lecteur();

        System.out.println("--- Saisie Lecteur 1 ---");
        l1.saisirLecteur();

        System.out.println("--- Saisie Lecteur 2 ---");
        l2.saisirLecteur();

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n===== MENU BIBLIOTHÈQUE =====");
            System.out.println("1. Ajouter un livre à L1");
            System.out.println("2. Ajouter un livre à L2");
            System.out.println("3. Retourner un livre (L1)");
            System.out.println("4. Retourner un livre (L2)");
            System.out.println("5. Afficher L1");
            System.out.println("6. Afficher L2");
            System.out.println("0. Quitter");
            System.out.print("Choix: ");
            choix = sc.nextInt();

            switch (choix) {
                case 1: l1.ajouterLivre(); break;
                case 2: l2.ajouterLivre(); break;
                case 3: l1.retournerLivre(); break;
                case 4: l2.retournerLivre(); break;
                case 5: l1.afficheLecteur(); break;
                case 6: l2.afficheLecteur(); break;
            }

        } while (choix != 0);

        System.out.println("Au revoir !");
    }
}
