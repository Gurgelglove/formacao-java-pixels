package br.com.padua.exception;

/*
 * Lançada quando uma operação viola o ciclo de vida do carrinho/pedido:
 * finalizar carrinho vazio, mexer em pedido fechado, pagar pedido aberto ou já pago.
 */
public class PedidoInvalidoException extends RegraDeNegocioException {

    public PedidoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
