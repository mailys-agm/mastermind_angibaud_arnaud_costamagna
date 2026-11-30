/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_modele;

/**
 *
 * @author ninaarnaud
 */
public class Verification {

    public static void main(String[] args) {
        System.out.println(Combinaison.estValide("r b r v")); // true
        System.out.println(Combinaison.estValide("RBR"));     // false
        System.out.println(Combinaison.estValide("RBRX"));    // false

        Resultat r = Evaluateur.evaluer(new Combinaison("RBRV"), new Combinaison("BRRR"));
        System.out.println(r.getBienPlaces() + " BP, " + r.getMalPlaces() + " MP");
    }
}
