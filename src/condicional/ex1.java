package condicional;

import java.util.Scanner;

public class ex1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Integer numero;

        System.out.println("Digite um numero inteiro: ");
        numero = scanner.nextInt();

        if(numero < 0){
            System.out.printf("Numero %d, é negativo", numero);
        }else {
            System.out.printf("Numero %d, é positivo", numero);
        }
    }
}
