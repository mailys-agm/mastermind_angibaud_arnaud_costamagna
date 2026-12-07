/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind_ihm;

/**
 *
 * @author maily
 */
public class MainGraphique {

    public static void main(String[] args) {

        boolean demo = args.length > 0
                && "-demo".equals(args[0]);

        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}
