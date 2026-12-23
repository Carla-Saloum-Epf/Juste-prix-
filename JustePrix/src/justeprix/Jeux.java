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

    public Jeux() {
        Random random = new Random();
        this.nombreSecret = random.nextInt(100) + 1;
        this.essais = 0;
    }

    public void lancer() {
        Scanner scanner = new Scanner(System.in);
        int proposition = 0;

        System.out.println("=== Bienvenue au Juste Prix ===");
        System.out.println("Devinez le nombre mystere entre 1 et 100.");

        while (proposition != nombreSecret) {
            System.out.print("Votre proposition : ");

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

        scanner.close();
    }

}
