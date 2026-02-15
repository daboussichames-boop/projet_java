package bibliotheque;

import java.util.Scanner;

public class Lecteur {

    private String nom;
    private String prenom;
    private String genre;

    private Livre[] tabLivres;
    private int nbLivres;

    public Lecteur() {
        tabLivres = new Livre[3];
        nbLivres = 0;
    }

    public void saisirLecteur() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nom : ");
        nom = sc.nextLine();

        System.out.println("Prénom : ");
        prenom = sc.nextLine();

        do {
            System.out.println("Genre (Mr/Mme) : ");
            genre = sc.nextLine();
        } while (!genre.equals("Mr") && !genre.equals("Mme"));

        System.out.println("Création du premier livre : ");
        ajouterLivre();
    }

    public void ajouterLivre() {
        if (nbLivres >= 3) {
            System.out.println("Vous avez atteint le maximum de 3 livres.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("Type de livre ? (1=Roman, 2=Livre Scientifique)");
        int choix = sc.nextInt();
        sc.nextLine();

        Livre l;
        if (choix == 1) {
            l = new Roman();
        } else {
            l = new LivreScientifique();
        }

        l.saisirLivre();
        l.emprunter();

        tabLivres[nbLivres++] = l;

        System.out.println("Livre ajouté !");
    }

    public Livre rechercherLivre(int id) {
        for (int i = 0; i < nbLivres; i++) {
            if (tabLivres[i].getidLivre() == id)
                return tabLivres[i];
        }
        return null;
    }

    public void retournerLivre() {
        Scanner sc = new Scanner(System.in);
        System.out.print("ID du livre à retourner : ");
        int id = sc.nextInt();

        Livre l = rechercherLivre(id);

        if (l == null) {
            System.out.println("Livre introuvable !");
            return;
        }
        l.retourner();

        int index = -1;
        for (int i = 0; i < nbLivres; i++) {
            if (tabLivres[i].getidLivre() == id) {
                index = i;
            }
        }

        if (index != -1) {
            for (int i = index; i < nbLivres - 1; i++) {
                tabLivres[i] = tabLivres[i + 1];
            }
            tabLivres[nbLivres - 1] = null;
            nbLivres--;
        }

        System.out.println("Livre retourné et supprimé !");
    }

    public double totalValeurLivres() {
        double total = 0;
        for (int i = 0; i < nbLivres; i++) {
            total += tabLivres[i].getprix();
        }
        return total;
    }

    public void afficheLecteur() {
        System.out.println("\n--- Informations Lecteur ---");
        System.out.println(genre + " " + nom + " " + prenom);
        System.out.println("Livres empruntés: ");

        for (int i = 0; i < nbLivres; i++) {
            System.out.println(tabLivres[i]);
        }

        System.out.println("Valeur totale : " + totalValeurLivres() + " DT\n");
    }
}
