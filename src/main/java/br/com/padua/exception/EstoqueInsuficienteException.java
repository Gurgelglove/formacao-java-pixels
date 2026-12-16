package br.com.padua.exception;

/*
 * Lançada quando a quantidade pedida supera o estoque disponível do produto.
 * Além da mensagem, guarda o nome do produto, quanto foi pedido e quanto havia.
 */
public class EstoqueInsuficienteException extends RegraDeNegocioException {

    private final String nomeProduto;
    private final Integer solicitado;
    private final Integer disponivel;

    public EstoqueInsuficienteException(String nomeProduto, Integer solicitado, Integer disponivel) {
        super("Estoque insuficiente de " + nomeProduto
                + ": solicitado " + solicitado + ", disponível " + disponivel + ".");
        this.nomeProduto = nomeProduto;
        this.solicitado = solicitado;
        this.disponivel = disponivel;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public Integer getSolicitado() {
        return solicitado;
    }

    public Integer getDisponivel() {
        return disponivel;
    }
}
