package condicional;

import java.util.Scanner;

public class ex2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        Integer numero;

        System.out.println("Digite um numero interio: ");
        numero = scanner.nextInt();
        if(numero % 2 == 0){
            System.out.printf("Numero %d, é par", numero);
        }else {
            System.out.printf("Numero %d, é impar", numero);
        }
    }
}
