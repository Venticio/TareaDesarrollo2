import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);   
        System.out.println("Escriba una frase para invertir");
        String frase = scanner.nextLine();
        String fraseInvertida = "";
        int longitud = frase.length();

        for (int i = longitud - 1; i >= 0; i--) {
            fraseInvertida += frase.charAt(i);
        }
        

        System.out.println("La frase invertida es: " + fraseInvertida);

    }

}
