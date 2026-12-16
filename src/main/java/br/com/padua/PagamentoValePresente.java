package br.com.padua;

import br.com.padua.exception.PagamentoRecusadoException;

/*
 * EXERCÍCIO 1 (slide 24): mais uma forma de pagamento.
 * O Pedido NÃO muda: ele só conhece o contrato Pagamento.
 */
public class PagamentoValePresente implements Pagamento {

    private Double saldo;

    public PagamentoValePresente(Double saldo) {
        this.saldo = saldo;
    }

    public Double getSaldo() {
        return saldo;
    }

    @Override
    public String getNome() {
        return "Vale-presente";
    }

    @Override
    public Double calcularValorFinal(Double valor) {
        return valor;   // sem desconto nem taxa
    }

    @Override
    public void processar(Double valorFinal) {
        if (saldo < valorFinal) {
            throw new PagamentoRecusadoException("Vale-presente recusado: saldo R$ "
                    + String.format("%.2f", saldo) + " insuficiente (faltam R$ "
                    + String.format("%.2f", valorFinal - saldo) + ").");
        }
        saldo -= valorFinal;
        System.out.println("Vale-presente aprovado. Saldo restante: R$ " + String.format("%.2f", saldo));
    }
}
