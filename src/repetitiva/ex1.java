package repetitiva;

import java.util.Scanner;

public class ex1 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma senha: ");
        Integer senha = scanner.nextInt();

        while(senha != 2002){
            System.out.println("Senha Invalida");
            senha = scanner.nextInt();
        }
        System.out.println("Acesso concedido");
    }
}
