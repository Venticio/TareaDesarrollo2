import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escriba la primera palabra");
        String palabra1 = scanner.nextLine();
        System.out.println("Escriba la segunda palabra");
        String palabra2 = scanner.nextLine();

        if (palabra1.toLowerCase().equals(palabra2.toLowerCase())) {
            System.out.println("Las palabras son iguales");
        } else {
            System.out.println("Las palabras son diferentes");
        }

    }

}
