public class PagamentoPix implements Pagamento {
    @Override
    public String getNome() {
        return "PIX";
    }

    @Override
    public Double CalcularValorFinal(Double valor) {
        return  valor *  0.95;
    }

    @Override
    public Boolean processar(Double valorFinal) {
        System.out.println("Pix de R$ "+valorFinal+ " Aprovado");
        return true;
    }
}
