/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package justeprix;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author carla
 */
public class Jeux {

    private int nombreSecret;
    private int essais;
    private final int essaisMax = 10;

    public void initialiserPartie() {
        Random random = new Random();
        this.nombreSecret = random.nextInt(100) + 1;
        this.essais = 0;
    }

    public void lancer() {
        Scanner scanner = new Scanner(System.in);
        boolean rejouer = true;

        System.out.println("=== Bienvenue au Juste Prix ===");

        while (rejouer) {
            initialiserPartie();
            int proposition = 0;

            System.out.println("\nNouvelle partie ! Devinez le nombre entre 1 et 100.");
            System.out.println("Vous avez " + essaisMax + " essais maximum.");

            while (proposition != nombreSecret && essais < essaisMax) {
                System.out.print("Essai " + (essais + 1) + "/" + essaisMax + " - Votre proposition : ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Veuillez entrer un nombre entier valide.");
                    scanner.next();
                    continue;
                }

                proposition = scanner.nextInt();
                essais++;

                if (proposition < nombreSecret) {
                    System.out.println("C'est plus grand !");
                } else if (proposition > nombreSecret) {
                    System.out.println("C'est plus petit !");
                } else {
                    System.out.println("Bravo ! Vous avez trouve " + nombreSecret + " en " + essais + " essai(s) !");
                }
            }

            if (proposition != nombreSecret) {
                System.out.println("Perdu ! Le nombre mystere etait : " + nombreSecret);
            }

            System.out.print("Voulez-vous rejouer ? (o/n) : ");
            String reponse = scanner.next().trim().toLowerCase();
            rejouer = reponse.equals("o") || reponse.equals("oui");
        }

        System.out.println("Merci d'avoir joue !");
        scanner.close();
    }
}
