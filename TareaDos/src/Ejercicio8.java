import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escriba una contrasena");
        String contrasena = scanner.nextLine();
        boolean tieneMayuscula = false;
        boolean tamanoValido = contrasena.length() >= 8;

        for (int i = 0; i < contrasena.length(); i++) {
            char c = contrasena.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
                break;
            }
        }

        if (tamanoValido && tieneMayuscula) {
            System.out.println("La contrasena es valida.");
        } else {
            System.out.println("La contrasena no es valida.");
        }

    }

}
