package banco;

public class Conta {
    private Integer numeroConta;
    private String nome;
    private Double valor;

    public Conta (Integer numeroConta, String nome, Double valor){
        this.numeroConta = numeroConta;
        this.nome = nome;
        this.valor = valor;
    }
    public Integer getNumeroConta (){
        return numeroConta;
    };

    public String getNome (){
        return nome;
    };

    public Double getValor(){
        return valor;
    }




}
