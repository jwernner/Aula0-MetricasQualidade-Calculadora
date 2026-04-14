/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula0.metricasqualidade.calculadora;

/**
 *
 * @author jwern
 */
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE PROCESSAMENTO DE PAGAMENTO ===");

        System.out.print("Digite o valor da venda: ");
        double valor = sc.nextDouble();

        System.out.print("Digite o número de parcelas: ");
        int parcelas = sc.nextInt();

        sc.nextLine(); // limpar buffer

        System.out.print("Digite o tipo do cliente (VIP ou COMUM): ");
        String tipoCliente = sc.nextLine();

        System.out.print("Possui cupom? (true/false): ");
        boolean cupom = sc.nextBoolean();

        // Classe legada
        ProcessadorPagamentoLegado legado = new ProcessadorPagamentoLegado();
        double totalLegado = legado.processarVenda(valor, parcelas, 0, tipoCliente, cupom, "Sul");

        // Classe refatorada
        ProcessadorPagamentoRefatorado refatorado = new ProcessadorPagamentoRefatorado();
        double totalRefatorado = refatorado.processarVenda(valor, parcelas, tipoCliente, cupom);

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Total calculado pela versão legada: R$ " + totalLegado);
        System.out.println("Total calculado pela versão refatorada: R$ " + totalRefatorado);

        System.out.println("\n=== ANÁLISE DE QUALIDADE ===");
        System.out.println("1. Coesão:");
        System.out.println("A versão legada possui baixa coesão, pois uma única operação faz várias tarefas.");
        System.out.println("A versão refatorada melhora a coesão ao separar desconto e juros em métodos específicos.");

        System.out.println("\n2. Acoplamento:");
        System.out.println("A versão legada depende de vários parâmetros, alguns nem usados, como desconto e regiao.");
        System.out.println("Isso aumenta o acoplamento desnecessário.");
        System.out.println("A versão refatorada reduz parâmetros e deixa a operação mais enxuta.");

        System.out.println("\n3. Complexidade:");
        System.out.println("A versão legada concentra decisões em um único método, aumentando a complexidade.");
        System.out.println("A versão refatorada distribui as regras em métodos menores e mais fáceis de entender.");

        sc.close();
    }
}