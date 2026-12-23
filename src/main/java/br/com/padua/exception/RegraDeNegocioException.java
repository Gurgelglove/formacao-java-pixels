package br.com.padua.exception;

/*
 * EXCEÇÃO BASE DO E-COMMERCE
 *
 * Estende RuntimeException (unchecked): quem chama pode tratar com try/catch
 * sem poluir todas as assinaturas com "throws".
 *
 * Por herança, qualquer exceção específica da loja (EstoqueInsuficienteException,
 * PagamentoRecusadoException...) É UMA RegraDeNegocioException.
 */
public class RegraDeNegocioException extends RuntimeException {

    public RegraDeNegocioException(String mensagem) {
        super(mensagem);
    }
}
