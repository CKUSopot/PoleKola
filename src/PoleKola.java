import java.util.Scanner;

/**
 * Program do obliczania polu koła
 *  * ze wzoru promiń ^ 2 * Pi
 */

public class PoleKola {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Podaj promiń koła: ");
        float promin = scan.nextFloat();
        double poleKola = Math.pow(promin, 2) * Math.PI;
        System.out.printf("Koło o promieniu %.2f ma pole koła %.2f", promin, poleKola);//        Math.pow()
    }
}