package repetitiva;

import java.util.Scanner;

public class ex3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        Integer alcool =0;
        Integer gasolina = 0;
        Integer diesel = 0;
        Integer opcao = 0;




        while(opcao != 4){
            System.out.println("Digite uma das opçoes referentes: ");
            System.out.printf("1: alcool %n 2: gasolina %n 3: diesel %n 4: sair %n");
            opcao = scanner.nextInt();
           if (opcao == 1){
               alcool += 1;
           }else if(opcao == 2){
               gasolina += 1;
           }else if(opcao == 3){
               diesel += 1;
           }
            }
        System.out.printf("MUITO OBRIGADO %n Alcool: %d %n Gasolina: %d %n Diesel: %d %n", alcool,gasolina, diesel);
        }

    }

