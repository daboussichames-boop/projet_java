package bibliotheque;

import java.util.Scanner;

public class Roman extends Livre {

    private String auteur;

    public Roman() {
        super();
    }
    public String getauteur(){return auteur;}
    public void setauteur(String auteur){this.auteur=auteur;}

    @Override
    public void saisirLivre() {
        super.saisirLivre();
        Scanner sc = new Scanner(System.in);

        System.out.println("Auteur : ");
        this.auteur = sc.nextLine();
    }

    @Override
    public double calculerPenalite(int joursRetard) {
        return joursRetard * 1.0;
    }

    @Override
    public String toString() {
        return "Roman -> " + super.toString() + " | Auteur: " + auteur;
    }
}