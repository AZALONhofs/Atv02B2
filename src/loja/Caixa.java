package loja;

import java.util.Scanner;

public class Caixa {
    private double saldo;
    private int[] valoresNotas = {50, 20, 10, 5, 2};
    private int[] quantidadesNotas;
    
    public Caixa() {
        this.saldo = 400.00;
        this.quantidadesNotas = new int[5];
        quantidadesNotas[0] = 5; // R$ 50
        quantidadesNotas[1] = 5; // R$ 20
        quantidadesNotas[2] = 5; // R$ 10
        quantidadesNotas[3] = 0; // R$ 5
        quantidadesNotas[4] = 0; // R$ 2
    }
    
    public boolean podeDarTroco(double valorTroco) {
        if (valorTroco == 0) return true;
        
        double trocoRestante = valorTroco;
        int[] notasTemp = quantidadesNotas.clone();
        
        for (int i = 0; i < valoresNotas.length; i++) {
            int valor = valoresNotas[i];
            if (valor > trocoRestante) continue;
            
            int qtdNecessaria = (int) (trocoRestante / valor);
            int qtdDisponivel = notasTemp[i];
            int qtdUsar = Math.min(qtdNecessaria, qtdDisponivel);
            
            trocoRestante -= qtdUsar * valor;
            notasTemp[i] = qtdDisponivel - qtdUsar;
            
            if (trocoRestante == 0) break;
        }
        
        return trocoRestante == 0;
    }
    
    public void darTroco(double valorTroco) {
        System.out.printf("\nCalculando troco: R$ %.2f%n", valorTroco);
        System.out.println("Notas do troco:");
        
        double trocoRestante = valorTroco;
        boolean deuTroco = false;
        
        for (int i = 0; i < valoresNotas.length; i++) {
            int valor = valoresNotas[i];
            if (valor > trocoRestante) continue;
            
            int qtdNecessaria = (int) (trocoRestante / valor);
            int qtdDisponivel = quantidadesNotas[i];
            int qtdUsar = Math.min(qtdNecessaria, qtdDisponivel);
            
            if (qtdUsar > 0) {
                System.out.printf("R$ %d: %d notas%n", valor, qtdUsar);
                quantidadesNotas[i] = qtdDisponivel - qtdUsar;
                trocoRestante -= qtdUsar * valor;
                deuTroco = true;
            }
            
            if (trocoRestante == 0) break;
        }
        
        saldo -= valorTroco;
        
        if (!deuTroco) {
            System.out.println("Nenhuma nota necessária para o troco.");
        }
    }
    
    public void adicionarDinheiro(double valor) {
        saldo += valor;
        System.out.println("Digite as notas recebidas:");
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 0; i < valoresNotas.length; i++) {
            System.out.printf("Quantidade de notas de R$ %d: ", valoresNotas[i]);
            int qtd = scanner.nextInt();
            quantidadesNotas[i] += qtd; 
        }
    }
    
    public void exibirSaldo() {
        System.out.printf("\nSaldo do caixa: R$ %.2f%n", saldo);
        System.out.println("Notas disponíveis:");
        for (int i = 0; i < valoresNotas.length; i++) {
            System.out.printf("R$ %d: %d notas%n", valoresNotas[i], quantidadesNotas[i]);
        }
    }
    
    public double getSaldo() { return saldo; }
}