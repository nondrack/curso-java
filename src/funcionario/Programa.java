package funcionario;

import entidade.Funcionario;

import java.util.Locale;
import java.util.Scanner;

public class Programa {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Funcionario funcionario = new Funcionario();

        System.out.println("Digite o nome do funcionario: ");
        funcionario.nome = sc.nextLine();
        System.out.println("Digite o salário Bruto do funcionario: ");
        funcionario.salarioBruto = sc.nextDouble();
        System.out.println("Digite a taxa de imposto: ");
        funcionario.imposto = sc.nextDouble();

        System.out.printf("Nome do funcionario %s, salario liquido: $ %.2f ", funcionario.nome, funcionario.SalarioLiquido());
        System.out.printf("Digite a taxa de aumento do salario em percentagem: ");
        funcionario.AumentoDeSalario(sc.nextDouble());
        System.out.printf("Novo salario: $ %.2f", funcionario.salarioNovo);

        sc.close();

    }
}
