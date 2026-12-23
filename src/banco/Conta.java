package banco;

public class Conta {
    private Integer numeroConta;
    private String nome;
    private Double valorInicial;
    private Double valor;

    public Conta (Integer numeroConta, String nome, Double valorInicial){
        this.numeroConta = numeroConta;
        this.nome = nome;
        this.valorInicial = valorInicial;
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



}
