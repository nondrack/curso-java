package retangulo;

import entidade.Retangulo;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    static void main() {
        Retangulo ret = new Retangulo();
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a altura e largura: ");
        Retangulo.altura = sc.nextDouble();
        Retangulo.largura = sc.nextDouble();

        System.out.printf(" Area = %.2f%n Perimetro = %.2f%n Diagonal = %.2f%n", ret.Area(),ret.Perimetro(), ret.Diagonal());

        sc.close();
    }
}
