package calculadoras;

import java.util.Stack;

public class CalculadoraPosFixada {
    public int avaliar(String entrada) {
        String[] partes = entrada.split("\\ ");
        Stack<Integer> pilha = new Stack<>();

        for (String parte : partes) {
            if(parte.equals("+")){
                int operando2 = pilha.pop();
                int operando1 = pilha.pop();
                int soma = operando1 + operando2;
                pilha.push(soma);
            }else if(parte.equals("*")){
                int operando2 = pilha.pop();
                int operando1 = pilha.pop();
                int multiplicacao = operando1 * operando2;
                pilha.push(multiplicacao);
            }else if(parte.equals("-")){
                int operando2 = pilha.pop();
                int operando1 = pilha.pop();
                int subtracao = operando1 - operando2;
                pilha.push(subtracao);
            }else if(parte.equals("/")){
                int operando2 = pilha.pop();
                int operando1 = pilha.pop();
                int divisao = operando1 / operando2;
                pilha.push(divisao);
            }
            else{
                //if parte não é um inteiro, lança exceção
                if(!parte.matches("-?\\d+")){
                    throw new IllegalArgumentException("Entrada inválida: " + parte);
                }

                int operando = Integer.parseInt(parte);
                pilha.push(operando);
            }
        }
        return pilha.pop();
    }
}
