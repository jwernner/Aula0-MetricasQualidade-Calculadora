/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula0.metricasqualidade.calculadora;

/**
 *
 * @author jwern
 */
public class ProcessadorPagamentoLegado {

    // Exemplo de operação com baixa qualidade métrica
    public double processarVenda(double valor, int parcelas, double desconto, String tipoCliente, boolean cupom, String regiao) {
        double total = valor;

        // Alta complexidade por conta das decisões concentradas
        if (tipoCliente.equals("VIP")) {
            if (cupom) {
                total -= (valor * 0.15);
            } else {
                total -= (valor * 0.10);
            }
        }

        if (parcelas > 1) {
            total += (total * 0.05); // juros
        }

        return total;
    }
}
