/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_modele;

/**
 *
 * @author maily
 */
import java.util.Random;

public class Combinaison {
    public static final String COULEURS = "RBVJOM";
    private final String code;

    public Combinaison(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    // donne la lettre numéro 0, 1, 2 ou 3
    public String couleurA(int position) {
        return code.substring(position, position + 1);
    }

    // enlève les espaces et met en majuscules : "r b r v" devient "RBRV"
    public static String normaliser(String saisie) {
        if (saisie == null) return "";
        return saisie.replace(" ", "").toUpperCase();
    }

    // vrai si on a exactement 4 lettres parmi R B V J O M
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) return false;
        for (int i = 0; i < 4; i++) {
            if (COULEURS.indexOf(s.charAt(i)) == -1) return false;
        }
        return true;
    }

    // tire 4 lettres au hasard
    public static Combinaison tirer(Random hasard) {
        String c = "";
        for (int i = 0; i < 4; i++) {
            c = c + COULEURS.charAt(hasard.nextInt(COULEURS.length()));
        }
        return new Combinaison(c);
    }
}