package Contas;

import contas.ContaCashback;
import contas.Pagamento;
import contas.enums.TipoFormaDePagamento;
import contas.enums.TipoPerfil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContaCashbackTest {

    @Test
    void testSimple() {

        float valor = 100.0f;
        float saldoEsperado = 1.0f;
        TipoFormaDePagamento formaPagamento = TipoFormaDePagamento.CARTAO_CREDITO;
        TipoPerfil perfil = TipoPerfil.ESSENCIAL;
        float saldoInicial = 0.0f;

        ContaCashback cc = new ContaCashback(perfil, saldoInicial);
        Pagamento pagamento = new Pagamento(valor, formaPagamento, LocalDate.now());
        cc.registrarPagamento(pagamento);

        float saldoRetornado = cc.consultarSaldo();

        assertEquals(saldoEsperado, saldoRetornado);
    }

    @ParameterizedTest
    @CsvSource(value = {
            "ESSENCIAL, 100.0f, CARTAO_CREDITO, 1.0f",
            "ESSENCIAL, 100.0f, PIX, 2.0f",
            "ESSENCIAL, 100.0f, VALE_PREMIA, 0.0f",
            "ADITIVADO, 100.0f, CARTAO_CREDITO, 2.0f",
            "ADITIVADO, 100.0f, PIX, 4.0f",
            "ADITIVADO, 100.0f, VALE_PREMIA, 0.0f",
            "PREMIUM, 100.0f, CARTAO_CREDITO, 6.0f",
            "PREMIUM, 100.0f, PIX, 6.0f",
            "PREMIUM, 100.0f, VALE_PREMIA, 0.0f",
    })
    void testParametrizado(TipoPerfil perfil, Float valorPagamento, TipoFormaDePagamento formaPagamento, Float saldoEsperado) {
        float saldoInicial = 0.0f;

        ContaCashback cc = new ContaCashback(perfil, saldoInicial);
        Pagamento pagamento = new Pagamento(valorPagamento, formaPagamento, LocalDate.now());
        cc.registrarPagamento(pagamento);

        float saldoRetornado = cc.consultarSaldo();

        assertEquals(saldoEsperado, saldoRetornado);
    }

    @ParameterizedTest
    @CsvSource(value = {
            "ESSENCIAL, 1500.0f, CARTAO_CREDITO",
            "ADITIVADO, 1500.0f, CARTAO_CREDITO",
    })
    void testeLimiteDeDozeReaisPorTransacao(TipoPerfil perfil, Float valorPagamento, TipoFormaDePagamento formaPagamento) {
        float saldoEsperado = 12.0f;
        float saldoInicial = 0.0f;

        ContaCashback cc = new ContaCashback(perfil, saldoInicial);
        Pagamento pagamento = new Pagamento(valorPagamento, formaPagamento, LocalDate.now());
        cc.registrarPagamento(pagamento);

        float saldoRetornado = cc.consultarSaldo();

        assertEquals(saldoEsperado, saldoRetornado);
    }

    @Test
    void testeMultiplosPagamentos() {
        float saldoInicial = 0.0f;
        TipoPerfil perfil = TipoPerfil.PREMIUM;

        ContaCashback cc = new ContaCashback(perfil, saldoInicial);
        LocalDate hoje = LocalDate.now().minusDays(1);
        LocalDate ontem = hoje.minusDays(2);
        LocalDate doisDiasAtras = hoje.minusDays(3);
        LocalDate quinzeDiasAdiante = LocalDate.now().plusDays(15);
        LocalDate dezesseisDiasAdiante = LocalDate.now().plusDays(16);

        Pagamento pagamento1 = new Pagamento(1500.0f, TipoFormaDePagamento.CARTAO_CREDITO, hoje);
        Pagamento pagamento2 = new Pagamento(2000.0f, TipoFormaDePagamento.CARTAO_CREDITO, ontem);
        Pagamento pagamento3 = new Pagamento(3000.0f, TipoFormaDePagamento.CARTAO_CREDITO, doisDiasAtras);
        Pagamento pagamento4 = new Pagamento(3000.0f, TipoFormaDePagamento.CARTAO_CREDITO, quinzeDiasAdiante);
        Pagamento pagamento5 = new Pagamento(3000.0f, TipoFormaDePagamento.CARTAO_CREDITO, dezesseisDiasAdiante);

        cc.registrarPagamento(pagamento1);
        cc.registrarPagamento(pagamento2);
        cc.registrarPagamento(pagamento3);
        cc.registrarPagamento(pagamento4);
        cc.registrarPagamento(pagamento5);

        float saldoRetornado = cc.consultarSaldo();
        float saldoEsperado = 24.0f;

        assertEquals(saldoEsperado, saldoRetornado);
    }
}
