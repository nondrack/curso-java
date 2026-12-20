package conversor;

import entidade.ConversorDeMoedas;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite qual o valor do dolar atualmente: ");
        ConversorDeMoedas.priceDolar = sc.nextDouble();
        System.out.println("Digite quantos dolar quer comprar: ");
        ConversorDeMoedas.quantosDolarCoprar = sc.nextDouble();

        System.out.printf("Para conseguir ter U$ %.2f, terá que gastar R$ %.2f",ConversorDeMoedas.quantosDolarCoprar,ConversorDeMoedas.valorFinalIOF());


        sc.close();
    }

}
