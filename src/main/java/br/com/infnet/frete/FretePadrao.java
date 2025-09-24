package br.com.infnet.frete;

import br.com.infnet.entrega.Entrega;

public class FretePadrao implements CalculadoraFrete {
    private static final double FATOR_PESO = 1.2;

    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPeso() * FATOR_PESO;
    }
}
