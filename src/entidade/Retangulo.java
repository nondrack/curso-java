package entidade;

public class Retangulo {
    public static Double altura;
    public static Double largura;


    public Double Area () {
        return altura * largura;
    };
    public Double Perimetro () {
        return (altura + largura) * 2;
    };
    public Double Diagonal () {
        return Math.sqrt((Math.pow(altura,2) + Math.pow(largura,2)));
    };
}
