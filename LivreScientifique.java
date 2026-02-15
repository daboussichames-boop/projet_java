package bibliotheque;

import java.util.Scanner;

public class LivreScientifique extends Livre {

    private String domaine;

    public LivreScientifique() {
        super();
    }
    public String getDomaine(){return domaine;}
    public void setDomaine(String domaine){this.domaine=domaine;}

    @Override
    public void saisirLivre() {
        super.saisirLivre();
        Scanner sc = new Scanner(System.in);

        System.out.println("Domaine scientifique : ");
        this.domaine = sc.nextLine();
    }

    @Override
    public double calculerPenalite(int joursRetard) {
        return joursRetard * 2.0;
    }

    @Override
    public String toString() {
        return "Livre Scientifique -> " + super.toString() + " | Domaine: " + domaine;
    }
}