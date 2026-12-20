package entidade;

public class ConversorDeMoedas{
    public static Double priceDolar;
    public static Double quantosDolarCoprar;

    public static Double conversorDeDolar() {
        return priceDolar * quantosDolarCoprar;
    };
    public static Double valorFinalIOF() {
        return (priceDolar * quantosDolarCoprar)* 1.06;
    };

}
