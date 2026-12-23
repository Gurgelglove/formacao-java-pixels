package br.com.padua;

import br.com.padua.exception.DadoInvalidoException;
import br.com.padua.exception.EstoqueInsuficienteException;
import br.com.padua.exception.PagamentoRecusadoException;
import br.com.padua.exception.PedidoInvalidoException;
import br.com.padua.exception.RegraDeNegocioException;

/*
 * EXCEÇÕES E TRATAMENTO NO E-COMMERCE
 *
 * Antes: erros de regra de negócio só imprimiam System.out.println e
 * devolviam void/null/false. Quem chamava o método nem sabia que falhou.
 *
 * Agora: cada regra violada lança uma exceção customizada (throw), e
 * quem chama decide como reagir com try / catch / finally.
 */
public class Main {
    public static void main(String[] args) {

        Cliente ana = new Cliente(1, "Ana", "ana@email.com", "85999999999", "Rua A, 10", "12345678900");
        Categoria informatica = new Categoria(1, "Informática");
        Categoria cursos = new Categoria(3, "Cursos online");

        Produto mouse = new Produto(1, "Mouse sem fio", 80.0, 5, informatica);
        ProdutoFisico notebook = new ProdutoFisico(5, "Notebook", 3500.0, 2, informatica, 2.5);
        ProdutoDigital cursoJava = new ProdutoDigital(4, "Curso Java Online", 199.9, cursos, "https://loja.com/download/curso-java");

        // 1. DADO INVÁLIDO: try / catch em validações de entrada.
        System.out.println("== 1. DadoInvalidoException ==");
        try {
            mouse.setPreco(-50.0);
        } catch (DadoInvalidoException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }

        try {
            ana.definirSenha("123");
        } catch (DadoInvalidoException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        System.out.println("Preço do mouse segue protegido: R$ " + String.format("%.2f", mouse.getPreco()));

        // 2. ESTOQUE INSUFICIENTE: exceção carregando dados extras do erro.
        System.out.println("== 2. EstoqueInsuficienteException ==");
        Carrinho carrinho = new Carrinho(ana);
        try {
            carrinho.adicionar(notebook, 10);
        } catch (EstoqueInsuficienteException e) {
            System.out.println("Erro capturado: " + e.getMessage());
            System.out.println("Sugestão: adicione no máximo " + e.getDisponivel()
                    + " unidade(s) de " + e.getNomeProduto() + ".");
        }

        // 3. PEDIDO INVÁLIDO: carrinho vazio não pode virar pedido.
        System.out.println("== 3. PedidoInvalidoException ==");
        try {
            carrinho.finalizarCompra();
        } catch (PedidoInvalidoException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }

        // 4. PAGAMENTO RECUSADO + finally: o código sempre passa pelo finally.
        System.out.println("== 4. PagamentoRecusadoException e finally ==");
        carrinho.adicionar(mouse, 2);
        carrinho.adicionar(cursoJava, 1);
        Pedido pedido = carrinho.finalizarCompra();

        try {
            pedido.pagar(new PagamentoCartao("4321", 9));
        } catch (PagamentoRecusadoException e) {
            System.out.println("Pagamento recusado: " + e.getMessage());
        } finally {
            System.out.println("Status após tentativa com cartão: " + pedido.getStatus());
        }

        try {
            pedido.pagar(new PagamentoValePresente(300.0));
        } catch (PagamentoRecusadoException e) {
            System.out.println("Pagamento recusado: " + e.getMessage());
        } finally {
            System.out.println("Status após tentativa com vale: " + pedido.getStatus());
        }

        // Agora com saldo suficiente: aprovado, sem exceção.
        pedido.pagar(new PagamentoValePresente(500.0));
        System.out.println("Status final do pedido: " + pedido.getStatus());

        // 5. MÚLTIPLOS CATCH E POLIMORFISMO DE EXCEÇÕES:
        //    Sempre do tipo mais ESPECÍFICO para o mais GENÉRICO.
        System.out.println("== 5. Múltiplos catch e polimorfismo ==");
        try {
            pedido.pagar(new PagamentoPix("ana@email.com"));   // já está pago!
        } catch (PagamentoRecusadoException e) {
            System.out.println("Falha no meio de pagamento: " + e.getMessage());
        } catch (PedidoInvalidoException e) {
            System.out.println("Regra do pedido violada: " + e.getMessage());
        } catch (RegraDeNegocioException e) {
            System.out.println("Outra regra de negócio: " + e.getMessage());
        }
    }
}
