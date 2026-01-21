import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        System.out.println("Escriba una frase");
        String frase = scanner.nextLine();
        for (int i = 0; i < frase.length(); i++) {
            char caracterActual = frase.toLowerCase().charAt(i);
            if (caracterActual == 'a' || caracterActual == 'e' || caracterActual == 'i' || caracterActual == 'o' || caracterActual == 'u') {
                contador++;
            }
        }

        System.out.println("La cantidad de vocales en la frase es: " + contador);
        
    }



}
        
