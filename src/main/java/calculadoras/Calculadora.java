package calculadoras;

public class Calculadora {
    public int avaliar(String expressao){
        int soma = 0;
        for(String parcela : expressao.split("\\+")){
            soma = Integer.parseInt(parcela);
        }
        return soma;
    }
}