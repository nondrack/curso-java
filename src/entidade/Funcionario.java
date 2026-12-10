package entidade;

public class Funcionario {

    public static String nome;
    public static Double salarioBruto;
    public static Double imposto;
    public static Double salarioNovo;

    public Double SalarioLiquido () {
        return salarioBruto - imposto;
    };
    public void AumentoDeSalario (Double porcentagem) {
        salarioNovo = SalarioLiquido() + ((salarioBruto / 100) * porcentagem);
    };
}
