package condicional;

import java.util.Scanner;

public class ex3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        Integer A, B;

        System.out.println("Digite dois numeros inteiros: ");
        A = scanner.nextInt();
        B = scanner.nextInt();


        if((A > B) && (A % B == 0)){
            System.out.printf("Os numeros, %d e %d, são multiplos", A , B);
        }else if((B > A)&&(B % A == 0)){
            System.out.printf("Os numeros, %d e %d, são multiplos", A, B);
        }else {
            System.out.println("Os numeros não são multiplos");
        }
    }
}
