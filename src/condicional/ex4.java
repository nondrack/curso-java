package condicional;

import java.util.Scanner;

public class ex4 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        Integer hinicial, hfinal, duracao;

        System.out.println("Digite a hora inicial e a hora final de um jogo: ");
        hinicial = scanner.nextInt();
        hfinal = scanner.nextInt();

        if(hinicial >= hfinal){
            duracao = (24 - hinicial) + hfinal;
            System.out.printf("A duração do jogo foi de: %d, horas ",duracao);

        } else if (hinicial < hfinal) {
            duracao = hfinal - hinicial;
            System.out.printf("A duração do jogo foi de %d, horas", duracao);
        }else {
            System.out.println("Hora digitada não pode ser negativa, ou invalida");
        }

    }
}
