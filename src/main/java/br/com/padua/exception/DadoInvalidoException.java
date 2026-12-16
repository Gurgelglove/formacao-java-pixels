package br.com.padua.exception;

/*
 * Lançada quando um valor de entrada viola uma regra de validação
 * (preço negativo, e-mail sem @, senha curta, desconto fora de 0..100, etc.).
 */
public class DadoInvalidoException extends RegraDeNegocioException {

    public DadoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
