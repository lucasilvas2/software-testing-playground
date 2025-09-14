package contas;

import contas.enums.TipoFormaDePagamento;

import java.time.LocalDate;

public class Pagamento {
    float valor;
    TipoFormaDePagamento tipoFormaDePagamento;
    LocalDate dataPagamento;
    float cashbackRecebido;

    public Pagamento(float valor, TipoFormaDePagamento tipoFormaDePagamento, LocalDate dataPagamento) {
        this.valor = valor;
        this.tipoFormaDePagamento = tipoFormaDePagamento;
        this.dataPagamento = dataPagamento;
    }

    public void setCashbackRecebido(float cashback){
        this.cashbackRecebido = cashback;
    }

    public float getCashbackRecebido() {
        return cashbackRecebido;
    }
}
