public interface Pagamento {
    String getNome();
    Double CalcularValorFinal(Double valor);
    Boolean processar(Double valorFinal);

}
