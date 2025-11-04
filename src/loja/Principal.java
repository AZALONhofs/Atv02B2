package loja;

import java.util.Scanner;

public class Principal {
    private static Loja loja = new Loja();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            System.out.println("\n-- SISTEMA DA LOJA--");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Realizar venda");
            System.out.println("4 - Exibir saldo do caixa");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1: cadastrarProduto(); break;
                case 2: listarProdutos(); break;
                case 3: realizarVenda(); break;
                case 4: exibirSaldoCaixa(); break;
                case 0: System.out.println("Saindo do sistema..."); break;
                default: System.out.println("Opção inválida!");
            }
            
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void cadastrarProduto() {
        System.out.println("\n--- CADASTRAR PRODUTO ---");
        
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();
        
        System.out.print("Preço: R$ ");
        double preco = scanner.nextDouble();
        
        System.out.print("Estoque inicial: ");
        int estoque = scanner.nextInt();
        scanner.nextLine();
        
        try {
            loja.cadastrarProduto(nome, preco, estoque);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private static void listarProdutos() {
        loja.listarProdutos();
    }
    
    private static void realizarVenda() {
        System.out.println("\n--- REALIZAR VENDA ---");
        
        if (loja.getProdutos().isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
            return;
        }
        
        loja.listarProdutos();
        System.out.print("Escolha o número do produto: ");
        int indice = scanner.nextInt() - 1;
        
        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();
        
        System.out.print("Valor pago: R$ ");
        double valorPago = scanner.nextDouble();
        scanner.nextLine();
        
        try {
            loja.realizarVenda(indice, quantidade, valorPago);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private static void exibirSaldoCaixa() {
        loja.exibirSaldoCaixa();
    }
}