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

    public static Resultat evaluer(Combinaison secret,
                                   Combinaison proposition) {

        int bienPlaces = 0;
        int malPlaces = 0;

        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        for (int i = 0; i < 4; i++) {

            String couleurSecret = secret.couleurA(i);
            String couleurProposition = proposition.couleurA(i);

            if (couleurSecret.equals(couleurProposition)) {
                bienPlaces++;
            } else {

                int indiceSecret =
                        Combinaison.COULEURS.indexOf(couleurSecret);

                int indiceProposition =
                        Combinaison.COULEURS.indexOf(couleurProposition);

                resteSecret[indiceSecret]++;
                resteProposition[indiceProposition]++;
            }
        }

        for (int i = 0; i < 6; i++) {
            malPlaces += Math.min(resteSecret[i],
                                  resteProposition[i]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }
}