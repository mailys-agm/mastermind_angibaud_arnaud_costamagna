/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_modele;

/**
 *
 * @author ninaarnaud
 */
import java.util.Random;

public class Verification {

    public static void main(String[] args) {

        // JALON 1

        System.out.println("JALON 1");

        System.out.println(Combinaison.COULEURS.charAt(0));
        System.out.println(Combinaison.COULEURS.charAt(5));
        System.out.println(Combinaison.COULEURS.indexOf("B"));
        System.out.println(Combinaison.COULEURS.indexOf("M"));
        System.out.println(Combinaison.COULEURS.indexOf("X"));

        System.out.println(Combinaison.estValide("r b r v"));
        System.out.println(Combinaison.estValide("RRRR"));
        System.out.println(Combinaison.estValide("RBR"));
        System.out.println(Combinaison.estValide("RBRVX"));
        System.out.println(Combinaison.estValide("R ?RV"));
        System.out.println(Combinaison.estValide(""));

        Combinaison combinaison =
                new Combinaison(Combinaison.normaliser("r b r v"));

        for (int i = 0; i < 4; i++) {
            System.out.print(combinaison.couleurA(i) + " ");
        }

        System.out.println();

        Random hasard1 = new Random(12);
        Random hasard2 = new Random(12);

        Combinaison c1 = Combinaison.tirer(hasard1);
        Combinaison c2 = Combinaison.tirer(hasard2);

        System.out.println(c1.getCode().equals(c2.getCode()));
        System.out.println(Combinaison.estValide(c1.getCode()));


        // JALON 2

        System.out.println("JALON 2");

        String[] secrets = {
            "RBRV", "RBRV", "RBRV",
            "RBRV", "RBRV", "RBVJ",
            "RRBB", "RRRR", "RBVJ",
            "RBVJ", "RBRV", "RBRV", "RBRV"
        };

        String[] propositions = {
            "RBRV", "JJOO", "RRRR",
            "BRRR", "BRVR", "BBOO",
            "BBRR", "RBBB", "RBVM",
            "OBOO", "BRRR", "JJOO", "BRRR"
        };

        for (int i = 0; i < secrets.length; i++) {

            Resultat resultat = Evaluateur.evaluer(
                    new Combinaison(secrets[i]),
                    new Combinaison(propositions[i]));

            System.out.println(secrets[i] + " / "
                    + propositions[i] + " : "
                    + resultat.getBienPlaces() + " BP / "
                    + resultat.getMalPlaces() + " MP");
        }


        // JALON 3

        System.out.println("JALON 3");

        Partie partie = new Partie(new Combinaison("RBRV"));

        partie.proposer("JJOO");
        partie.proposer("RRRR");
        partie.proposer("BRRR");

        Essai essai = partie.getEssai(1);

        System.out.println(essai.getProposition().getCode());
        System.out.println(essai.getResultat().getBienPlaces());
        System.out.println(essai.getResultat().getMalPlaces());


        // JALON 4

        System.out.println("JALON 4");

        Partie partie1 = new Partie(new Combinaison("RBRV"));

        System.out.println(partie1.getSecretRevele());

        System.out.println(partie1.proposer("XYZ"));
        System.out.println(partie1.getNombreEssais());

        System.out.println(partie1.proposer("b r r r"));
        System.out.println(partie1.getNombreEssais());

        Partie partie2 = new Partie(new Combinaison("RBRV"));

        for (int i = 0; i < 9; i++) {
            partie2.proposer("JJOO");
        }

        partie2.proposer("RBRV");

        System.out.println(partie2.getEtat());
        System.out.println(partie2.getNombreEssais());
        System.out.println(partie2.getSecretRevele());

        System.out.println(partie2.proposer("JJOO"));
        System.out.println(partie2.getNombreEssais());

        Partie partie3 = new Partie(new Combinaison("RBRV"));

        for (int i = 0; i < 10; i++) {
            partie3.proposer("JJOO");
        }

        System.out.println(partie3.getEtat());
        System.out.println(partie3.getNombreEssais());
        System.out.println(partie3.getSecretRevele());
    }
}
