package loja;

import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Produto> produtos;
    private Caixa caixa;
    
    public Loja() {
        this.produtos = new ArrayList<>();
        this.caixa = new Caixa();
    }
    
    public void cadastrarProduto(String nome, double preco, int estoque) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                throw new IllegalArgumentException("Produto com este nome já existe!");
            }
        }
        
        Produto novoProduto = new Produto(nome, preco, estoque);
        produtos.add(novoProduto);
        System.out.println("Produto cadastrado com sucesso!");
    }
    
    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
            return;
        }
        
        System.out.println("-- PRODUTOS CADASTRADOS --");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println((i + 1) + " - " + produtos.get(i));
        }
    }
    
    public void realizarVenda(int indiceProduto, int quantidade, double valorPago) {
        if (indiceProduto < 0 || indiceProduto >= produtos.size()) {
            throw new IllegalArgumentException("Produto inválido!");
        }
        
        Produto produto = produtos.get(indiceProduto);
        double valorTotal = produto.getPreco() * quantidade;
        
        if (valorPago < valorTotal) {
            throw new IllegalArgumentException("Valor pago é insuficiente!");
        }
        
        double troco = valorPago - valorTotal;
        
        if (troco > 0 && !caixa.podeDarTroco(troco)) {
            throw new IllegalArgumentException("Não há notas suficientes para o troco!");
        }
        
        produto.vender(quantidade);
        caixa.adicionarDinheiro(valorPago);
        
        System.out.printf("Venda realizada! Total: R$ %.2f%n", valorTotal);
        
        if (troco > 0) {
            caixa.darTroco(troco);
        }
    }
    
    public void exibirSaldoCaixa() {
        caixa.exibirSaldo();
    }
    
    // Getters
    public List<Produto> getProdutos() { return produtos; }
    public Caixa getCaixa() { return caixa; }
}