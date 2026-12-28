package banco;

public class Conta {
    private Integer numeroConta;
    private String nome;
    private Double valor;

    public Conta (Integer numeroConta, String nome, Double depositoInicial){
        this.numeroConta = numeroConta;
        this.nome = nome;
        deposito(depositoInicial);
    }
    public Conta (Integer numeroConta, String nome){
        this.numeroConta = numeroConta;
        this.nome =  nome;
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

    public void deposito(Double amount){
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
                + valor;
    };




}
