package bibliotheque;

import java.util.Scanner;

public abstract class Livre {

    private int idLivre;
    private String titre;
    private double prix;
    private int nbEmprunts;

    private static int counter = 1;

    public Livre() {
        this.idLivre = counter++;
        this.nbEmprunts = 0;
    }

    public int getidLivre() {return idLivre;}
    public void setidLivre(int idLivre) {this.idLivre = idLivre;}
    public String gettitre(){ return titre ;}
    public void settitre(String titre){this.titre=titre;}
    public double getprix(){return prix;}
    public void setprix(double prix){this.prix=prix;}
    public int getNbEmprunts(){return nbEmprunts ;}

    public void saisirLivre() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Titre du livre : ");
        this.titre = sc.nextLine();

        System.out.println("Prix du livre : ");
        this.prix = sc.nextDouble();
    }

    public void emprunter() {
        this.nbEmprunts++;
        System.out.println("Livre emprunté avec succès !");
    }

    public void retourner() {
        System.out.println("Livre retourné !");
    }

    public abstract double calculerPenalite(int joursRetard);

    @Override
    public String toString() {
        return "ID: " + idLivre +
                " | Titre: " + titre +
                " | Prix: " + prix +
                " | Emprunts: " + nbEmprunts;
    }
}
