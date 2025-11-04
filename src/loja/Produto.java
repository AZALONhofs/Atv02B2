package loja;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;
    
    public Produto(String nome, double preco, int estoque) {
        setNome(nome);
        setPreco(preco);
        setEstoque(estoque);
    }
    
    public String getNome() { return nome; }
    
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }
        this.nome = nome;
    }
    
    public double getPreco() { return preco; }
    
    public void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero!");
        }
        this.preco = preco;
    }
    
    public int getEstoque() { return estoque; }
    
    public void setEstoque(int estoque) {
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque não pode ser negativo!");
        }
        this.estoque = estoque;
    }
    
    public void vender(int quantidade) {
        if (quantidade > estoque) {
            throw new IllegalArgumentException("Estoque insuficiente!");
        }
        estoque -= quantidade;
    }
    
    @Override
    public String toString() {
        return String.format("Produto: %s | Preço: R$ %.2f | Estoque: %d", nome, preco, estoque);
    }
}