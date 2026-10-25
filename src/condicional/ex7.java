package condicional;

import java.util.Locale;
import java.util.Scanner;

public class ex7 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        Double x, y;
        System.out.println("Digite dois valores de coordenadas: x, y ");
        x = scanner.nextDouble();
        y = scanner.nextDouble();

        if (x > 0 && y > 0){
            System.out.println("Q1");
        }else if(x < 0 && y > 0 ){
            System.out.println("Q2");
        }else if(x < 0 && y < 0){
            System.out.println("Q3");
        }else if (x > 0 && y <0){
            System.out.println("Q4");
        }else {
            System.out.println("Origem");
        }

        scanner.close();
    }
}
