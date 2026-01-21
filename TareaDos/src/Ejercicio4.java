import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escriba una frase");
        String frase = scanner.nextLine();
        System.out.println("Frase original: " + frase + "\nFrase en mayusculas: " + frase.toUpperCase() + 
        "\nFrase en minusculas: " + frase.toLowerCase());
    }

}
