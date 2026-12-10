package entidade;

public class Boletin {

    public static String nome;
    public static Double nota1, nota2, nota3, resultado;

    public Double notaTotal () {
        return resultado = nota1 + nota2 + nota3;
    };
    public Double faltaNota () {
       if (notaTotal() < 60.0) {
            return 60.0 - notaTotal();
       }else {
           return 0.0;
       }
    };
}
