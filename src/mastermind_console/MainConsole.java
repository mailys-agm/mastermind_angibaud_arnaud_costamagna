/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_console;

/**
 *
 * @author ninaarnaud
 */
import java.util.Scanner;
import java.util.Random;
import mastermind_modele.*;

public class MainConsole {

    static void afficherLigne(int numero, Essai essai) {

        System.out.printf("%-8d", numero);

        if (essai == null) {

            System.out.println(". . . .       -     -");

        } else {

            for (int i = 0; i < 4; i++) {
                System.out.print(
                        essai.getProposition().couleurA(i) + " ");
            }

            System.out.printf("      %d     %d%n",
                    essai.getResultat().getBienPlaces(),
                    essai.getResultat().getMalPlaces());
        }
    }

    static void afficherPlateau(Partie partie) {

        System.out.println("Essai   Proposition   BP    MP");

        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {

            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }

    public static void main(String[] args) {

        boolean demo = args.length > 0
                && "-demo".equals(args[0]);

        Combinaison secret;

        if (demo) {
            secret = new Combinaison("RBRV");
        } else {
            secret = Combinaison.tirer(new Random());
        }

        Partie partie = new Partie(secret);

        Scanner sc = new Scanner(System.in);

        while (true) {

            afficherPlateau(partie);

            System.out.println("Essais utilises : "
                    + partie.getNombreEssais() + "/10");

            if (partie.estTerminee()) {

                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Victoire en "
                            + partie.getNombreEssais()
                            + " essai(s)");
                } else {
                    System.out.println("Partie perdue");
                }

                System.out.println("Secret : "
                        + partie.getSecretRevele());

                break;
            }

            System.out.println(
                    "Entrez quatre couleurs parmi R, B, V, J, O, M");

            if (!sc.hasNextLine()) {
                break;
            }

            String saisie = sc.nextLine();

            if (!partie.proposer(saisie)) {
                System.out.println(
                        "Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }

        sc.close();
    }
}
