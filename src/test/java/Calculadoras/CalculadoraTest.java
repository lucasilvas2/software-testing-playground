package Calculadoras;

import calculadoras.CalculadoraPosFixada;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

public class CalculadoraTest {
    //	@Test
//    @DisplayName("Expressão simples deve ser avaliada corretamente")
//	void deveAvaliarCorretamente(){
//        Triple-a
//        Calculadora calculadoraTest = new Calculadora();
//        int soma = calculadoraTest.avaliar("1+2+3");
//        assertEquals(6, soma);
//    }

//    @Test
//    @DisplayName("Deve avaliar expressão simples em notação pós-fixa corretamente")
//    void deveAvaliarCalculadoraPosFixaExpressaoSimples(){ //should do
//        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
//        String entrada = "1 2 +";
//
//        int valorEsperado = 3;
//        int valorCalculado = calculadoraTest.avaliar(entrada);
//        assertEquals(valorEsperado, valorCalculado);
//    }
//
//    @Test
//    @DisplayName("Deve avaliar expressão complexa em notação pós-fixa corretamente")
//    void deveAvaliarCalculadoraPosFixaExpressaoComplexa(){ //should do
//        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
//        String entrada = "1 2 + 3 +";
//
//        int valorEsperado = 6;
//        int valorCalculado = calculadoraTest.avaliar(entrada);
//        assertEquals(valorEsperado, valorCalculado);
//    }
//
//    @Test
//    void deveAvaliarMultiplicacao(){ //should do
//        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
//        String entrada = "1 2 * 3 +";
//
//        int valorEsperado = 5;
//        int valorCalculado = calculadoraTest.avaliar(entrada);
//        assertEquals(valorEsperado, valorCalculado);
//    }
//
//    @Test
//    void deveAvaliarMultiplicacaoComposta(){
//        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
//        String entrada = "2 3 * 5 *";
//
//        int valorEsperado = 30;
//        int valorCalculado = calculadoraTest.avaliar(entrada);
//        assertEquals(valorEsperado, valorCalculado);
//    }
//
//    @Test
//    void deveAvaliarSomaEMultiplicacao(){
//        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
//        String entrada = "2 3 * 5 +";
//
//        int valorEsperado = 11;
//        int valorCalculado = calculadoraTest.avaliar(entrada);
//        assertEquals(valorEsperado, valorCalculado);
//    }

    @BeforeEach
    void setup(){
        //Executa antes de cada teste
    }

    @BeforeAll
    static void setupAll(){
        //Executa uma vez antes de todos os testes
    }

    @AfterEach
    void tearDown(){
        //Executa depois de cada teste
    }

    @AfterAll
    static void tearDownAll(){
        //Executa uma vez depois de todos os testes
    }

    @ParameterizedTest(name="Entrada: {0} = Resultado Esperado: {1}")
    @DisplayName("Deve avaliar várias expressões em notação pós-fixa corretamente")
    @CsvSource(value = {
            "1 2 +, 3",
            "1 2 + 3 +, 6",
            "1 2 * 3 +, 5",
            "2 3 * 5 *, 30",
            "2 3 * 5 +, 11",
            "10 5 + 2 * , 30",
            "10 5 2 * + , 20",
            "1 2 -, -1",
            "1 2 /, 0",
    })
    void testeParametrizado(String expressao, int resultadoEsperado){
        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
        int resultadoCalculado = calculadoraTest.avaliar(expressao);
        assertEquals(resultadoEsperado, resultadoCalculado);
    }

    @Test
    void testeUmaExececao(){ //should do
        CalculadoraPosFixada calculadoraTest = new CalculadoraPosFixada();
        String entrada = "1 A + ";

        /*
        Deve lançar uma exceção do tipo IlegalArgumentException
        com a mensagem "Entrada inválida"
        * */
        assertThrowsExactly(IllegalArgumentException.class, () -> {
            calculadoraTest.avaliar(entrada);
        });
    }
}
