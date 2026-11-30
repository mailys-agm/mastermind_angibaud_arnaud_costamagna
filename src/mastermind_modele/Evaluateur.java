/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_modele;

/**
 *
 * @author ninaarnaud
 */
public class Evaluateur {
public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;

        // 6 cases = une par couleur (R B V J O M), toutes à 0 au départ
        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        // TEMPS 1 : on compare position par position
        for (int i = 0; i < 4; i++) {
            String lettreSecret = secret.couleurA(i);
            String lettreProposee = proposition.couleurA(i);

            if (lettreSecret.equals(lettreProposee)) {
                bienPlaces = bienPlaces + 1;
            } else {
                int caseSecret = Combinaison.COULEURS.indexOf(lettreSecret);
                int caseProposee = Combinaison.COULEURS.indexOf(lettreProposee);
                resteSecret[caseSecret] = resteSecret[caseSecret] + 1;
                resteProposition[caseProposee] = resteProposition[caseProposee] + 1;
            }
        }

        // TEMPS 2 : pour chaque couleur, on garde le plus petit des deux compteurs
        for (int c = 0; c < 6; c++) {
            malPlaces = malPlaces + Math.min(resteSecret[c], resteProposition[c]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }
}
