import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escriba una palabra");
        String palabra = scanner.nextLine();
        System.out.println("Primer caracter: " + palabra.charAt(0) + ", Ultimo caracter: " + palabra.charAt(palabra.length() - 1));


    }

}
