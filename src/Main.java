import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        //Génération du nombre aléatoire
        Random random = new Random();
        int nombreSecret = random.nextInt(100) + 1;

        int essais = 0;
        Scanner scanner = new Scanner(System.in);

        // Contrainte pour dix essais uniquement
        while(essais < 10) {
            System.out.println("Dévinez le nombre");
            int devinette = scanner.nextInt();
            essais++;
            if(devinette > nombreSecret) {
                System.out.println("Nombre trop grand");
            }else if(devinette < nombreSecret) {
                System.out.println("Le nombre est trop petit");
            } else {
                System.out.println("Felicitation vous avez gagné");
                break;
            }

        }


    }





}
