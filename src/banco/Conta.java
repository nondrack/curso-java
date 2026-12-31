package banco;

public class Conta {
    private Integer numeroConta;
    private String nome;
    private double valor;

    public Conta (Integer numeroConta, String nome, Double valor ){
        this.numeroConta = numeroConta;
        this.nome = nome;
        depositoInicial(valor);
    }
    public Integer getNumeroConta (){
        return numeroConta;
    };

    public String getNome (){
        return nome;
    };
    public void setNome (String nome){
        this.nome = nome;
    }

    public Double getValor(){
        return valor;
    }

    public void depositoInicial(Double amount){
        valor += amount;
    }
    public void saque(Double amount){
        valor -= amount + 5.0;
    }

    public String toString(){
        return "Conta: "
                + numeroConta
                +", Nome: "
                + nome
                + ", Valor na conta $"
                + String.format("%.2f", valor);
    };




}
