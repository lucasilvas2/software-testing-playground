package contas;

import contas.enums.TipoFormaDePagamento;
import contas.enums.TipoPerfil;

import java.time.LocalDate;
import java.util.List;

public class ContaCashback {
    private TipoPerfil perfil;
    private float saldo;
    private List<Pagamento> pagamentos;

    public ContaCashback(TipoPerfil perfil, float saldoIncial) {
        this.perfil = perfil;
        this.saldo = saldoIncial;
        this.pagamentos = new java.util.ArrayList<>();
    }

    public void registrarPagamento(Pagamento pagamento) {
        float cashback = this.estimarCashback(pagamento);
        if (cashback > 12.0f) {
            cashback = 12.0f;
        }

        if (this.verificarSePagamentosNaSemanaExcedemLimite(pagamento)) {
            cashback = 0.0f;
        }

        pagamento.setCashbackRecebido(cashback);
        this.pagamentos.add(pagamento);
        this.saldo += cashback;

    }

    public float consultarSaldo() {
        return this.saldo;
    }

    //método privado para verificar os últimos pagamentos na semana/7dias
    public boolean verificarSePagamentosNaSemanaExcedemLimite(Pagamento novoPagamento) {
        if (this.pagamentos.isEmpty()) {
            return false;
        }

        // Não adicionamos o novo pagamento à lista, vamos verificá-lo separadamente
        List<Pagamento> pagamentosExistentes = new java.util.ArrayList<>(this.pagamentos);

        // Ordena os pagamentos existentes por data
        pagamentosExistentes.sort((p1, p2) -> p1.dataPagamento.compareTo(p2.dataPagamento));

        // Verifica se há um período de 7 dias que excede o limite
        for (int i = 0; i < pagamentosExistentes.size(); i++) {
            LocalDate dataInicial = pagamentosExistentes.get(i).dataPagamento;
            LocalDate dataFinal = dataInicial.plusDays(6);  // 7 dias incluindo o dia inicial

            // Verifica se o novo pagamento está dentro deste período
            boolean novoPagamentoEstaDentroDoPeriodo =
                    !novoPagamento.dataPagamento.isBefore(dataInicial) &&
                            !novoPagamento.dataPagamento.isAfter(dataFinal);

            // pulamos este período se o novo pagamento não estiver dentro dele
            if (!novoPagamentoEstaDentroDoPeriodo) {
                continue;
            }

            float totalCashbackNoPeriodo = 0.0f;

            // soma dos cashbacks dos pagamentos existentes no período
            for (Pagamento p : pagamentosExistentes) {
                if (!p.dataPagamento.isBefore(dataInicial) && !p.dataPagamento.isAfter(dataFinal)) {
                    totalCashbackNoPeriodo += p.getCashbackRecebido();
                }
            }

            // adiciona o cashback do novo pagamento
            totalCashbackNoPeriodo += estimarCashback(novoPagamento);

            // passou do limite de 12 reais no período
            if (totalCashbackNoPeriodo >= 12.0f) {
                return true;
            }
        }

        // verifica periodo começando na data do novo pagamento
        LocalDate dataInicial = novoPagamento.dataPagamento;
        LocalDate dataFinal = dataInicial.plusDays(6);

        float totalCashbackNoPeriodo = estimarCashback(novoPagamento);

        for (Pagamento p : pagamentosExistentes) {
            if (!p.dataPagamento.isBefore(dataInicial) && !p.dataPagamento.isAfter(dataFinal)) {
                totalCashbackNoPeriodo += p.getCashbackRecebido();
            }
        }

        return totalCashbackNoPeriodo > 12.0f;
    }

    private float estimarCashback(Pagamento pagamento) {
        TipoFormaDePagamento formaDePagamento = pagamento.tipoFormaDePagamento;
        float percentualCashback = 0.0f;

        if (TipoFormaDePagamento.CARTAO_CREDITO.equals(formaDePagamento)) {
            if (TipoPerfil.ESSENCIAL.equals(this.perfil)) {
                percentualCashback = 0.01f;
            } else if (TipoPerfil.ADITIVADO.equals(this.perfil)) {
                percentualCashback = 0.02f;
            } else if (TipoPerfil.PREMIUM.equals(this.perfil)) {
                percentualCashback = 0.06f;
            }
        } else if (TipoFormaDePagamento.PIX.equals(formaDePagamento)) {
            if (TipoPerfil.ESSENCIAL.equals(this.perfil)) {
                percentualCashback = 0.02f;
            } else if (TipoPerfil.ADITIVADO.equals(this.perfil)) {
                percentualCashback = 0.04f;
            } else if (TipoPerfil.PREMIUM.equals(this.perfil)) {
                percentualCashback = 0.06f;
            }
        }

        float cashback = pagamento.valor * percentualCashback;
        return Math.min(cashback, 12.0f);
    }
}
