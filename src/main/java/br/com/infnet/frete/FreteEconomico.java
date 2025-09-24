package br.com.infnet.frete;

import br.com.infnet.entrega.Entrega;

public class FreteEconomico implements CalculadoraFrete {
    private static final double FATOR_PESO = 1.1;
    private static final double DESCONTO = 5.0;

    @Override
    public double calcular(Entrega entrega) {
        double valorBruto = entrega.getPeso() * FATOR_PESO;
        return Math.max(0, valorBruto - DESCONTO); // Garante que o valor não seja negativo
    }
}
