package boletin;

import entidade.Boletin;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Boletin boletin = new Boletin();

        System.out.println("Digite o nome do aluno e as 3 notas dos semestres: ");
        boletin.nome = sc.nextLine();
        boletin.nota1 = sc.nextDouble();
        boletin.nota2 = sc.nextDouble();
        boletin.nota3 = sc.nextDouble();

        if(boletin.faltaNota() == 0){
            System.out.printf("%s, aprovado com nota final = %.2f",boletin.nome,boletin.notaTotal());
        }else {
            System.out.printf("%s, reprovado faltaou nota = %.2f, nota final = %.2f",boletin.nome,boletin.faltaNota(),boletin.notaTotal());
        }
        sc.close();
    }

}
