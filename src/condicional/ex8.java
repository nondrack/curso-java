package condicional;

import java.util.Locale;
import java.util.Scanner;

public class ex8 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        System.out.println("Digite seu salario: ");
        scanner.useLocale(Locale.US);
        Double salario = scanner.nextDouble();
        Double imposto;

        

        if(salario > 4500.00){
            imposto = (salario - 4500)*0.28 + 1500 * 0.18 + 1000 * 0.08;
            System.out.printf("R$ %.2f", imposto);
        } else if (salario > 3000.00 && salario <= 4500.00) {
            imposto = (salario - 3000)*0.18 + 1000* 0.08;
            System.out.printf("R$ %.2f", imposto);
        }else if(salario > 2000 && salario <= 3000){
            imposto = (salario - 2000)*0.08;
            System.out.printf("R$ %.2f", imposto);
        }else {
            System.out.print("Isento a imposto");
        }


        scanner.close();
    }
}
