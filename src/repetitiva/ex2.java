package repetitiva;

import java.util.Scanner;

public class ex2 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        Integer x,y;

        System.out.println("Digite os numeros dos quadrantes");
        x = scanner.nextInt();
        y = scanner.nextInt();

        while(x != 0 && y != 0){
            if(x > 0 && y > 0){
                System.out.println("Primeiro");
            }else if(x < 0 && y > 0){
                System.out.println("Segundo");
            }else if(x < 0 && y < 0){
                System.out.println("Terceiro");
            }else if(x > 0 && y < 0) {
                System.out.println("Quarto");
            }
            x = scanner.nextInt();
            y = scanner.nextInt();
        }

    }
}
