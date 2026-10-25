package condicional;

import java.util.Locale;
import java.util.Scanner;

public class ex6 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        Double numero;

        System.out.println("Digite um valor qualquer: ");
        scanner.useLocale(Locale.US);
        numero = scanner.nextDouble();

        if(numero >= 0 && numero <= 25){
            System.out.println("Intervalo (0,25)");
        }else if(numero > 25 && numero<= 50){
            System.out.println("Intervalo (25,50)");
        } else if (numero > 50 && numero <= 75) {
            System.out.println("Intervalor (50,75)");
        } else if (numero > 75 && numero <= 100) {
            System.out.println("Intervalor (75,100)");
        }else {
            System.out.println("Os numeros não estão dentro dos intervcalos");
        }
    }
}
