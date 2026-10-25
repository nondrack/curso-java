package condicional;

import java.util.Locale;
import java.util.Scanner;

public class ex5 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int codigo, quant;
        Locale.setDefault(Locale.US);
        Double preco, valor;

        System.out.println("Dgigite um codigo do produto ea quantidade : ");
        codigo = scanner.nextInt();
        quant = scanner.nextInt();


        if(codigo == 1){
            preco = 4.00;
            valor = quant * preco;
            System.out.printf("Total: R$ %.2f", valor);

        }else if(codigo == 2){
            preco = 4.50;
            valor = quant * preco;
            System.out.printf("Total: R$ %.2f", valor);

        }else if(codigo == 3){
            preco = 5.00;
            valor = quant * preco;
            System.out.printf("Total: R$ %.2f", valor);


        }else if(codigo == 4){
            preco = 2.00;
            valor = quant * preco;
            System.out.printf("Total: R$ %.2f", valor);
        }else if (codigo == 5){
            preco = 1.50;
            valor = quant * preco;
            System.out.printf("Total: R$ %.2f", valor);
        }else {
            System.out.println("Nao tem esse codigo na tabela: ");
        }
    }
}
