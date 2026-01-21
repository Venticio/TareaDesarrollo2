import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escriba una frase");
        String frase = scanner.nextLine();
        System.out.println("Escriba una palabra a buscar en la frase");
        String palabra = scanner.nextLine();

        if (frase.toLowerCase().contains(palabra.toLowerCase())) {
            System.out.println("La palabra se encuentra en la frase");
        } else {
            System.out.println("La palabra no se encuentra en la frase");
        }
        
    }

}
