/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula0.metricasqualidade.calculadora;

/**
 *
 * @author jwern
 */
public class ProcessadorPagamentoRefatorado {

    public double processarVenda(double valor, int parcelas, String tipoCliente, boolean cupom) {
        double total = valor;

        total = aplicarDesconto(total, tipoCliente, cupom);
        total = aplicarJuros(total, parcelas);

        return total;
    }

    private double aplicarDesconto(double valor, String tipoCliente, boolean cupom) {
        if (tipoCliente.equalsIgnoreCase("VIP")) {
            if (cupom) {
                return valor - (valor * 0.15);
            }
            return valor - (valor * 0.10);
        }

        return valor;
    }

    private double aplicarJuros(double valor, int parcelas) {
        if (parcelas > 1) {
            return valor + (valor * 0.05);
        }
        return valor;
    }
}
