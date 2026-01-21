import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserte una hilera de caracteres:");
        String hilera = scanner.nextLine();

        int longitud = hilera.length();
        System.out.println("La longitud de la hilera es: " + longitud);

    }

    


}
