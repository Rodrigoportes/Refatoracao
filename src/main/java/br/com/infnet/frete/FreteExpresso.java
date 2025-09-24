package br.com.infnet.frete;

import br.com.infnet.entrega.Entrega;

public class FreteExpresso implements CalculadoraFrete {
    private static final double FATOR_PESO = 1.5;
    private static final double TAXA_FIXA = 10.0;

    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPeso() * FATOR_PESO + TAXA_FIXA;
    }
}
