package banco;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Criando uma conta bancaria: ");
        System.out.print("Digite o numero da sua conta : ");
        Integer numeroConta = sc.nextInt();
        System.out.print("Digite seu nome : ");
        String nome = sc.next();
        System.out.print("Digite um valor inicial desejado: ");
        Double valorInicial = sc.nextDouble();
        Conta conta = new Conta (numeroConta, nome, valorInicial);

        System.out.println();
        System.out.println(conta);
    }
}
