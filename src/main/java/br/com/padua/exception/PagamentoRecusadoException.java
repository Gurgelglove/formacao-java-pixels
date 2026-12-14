package br.com.padua.exception;

/*
 * Lançada quando uma forma de pagamento recusa a cobrança
 * (parcelas inválidas no cartão, saldo insuficiente no vale-presente, etc.).
 */
public class PagamentoRecusadoException extends RegraDeNegocioException {

    public PagamentoRecusadoException(String mensagem) {
        super(mensagem);
    }
}
