package br.com.infnet.entrega;
import br.com.infnet.frete.*;
import java.util.HashMap;
import java.util.Map;

public class EtiquetaService {

    private final Map<TipoFrete, CalculadoraFrete> calculadoras;

    public EtiquetaService() {
        this.calculadoras = new HashMap<>();
        this.calculadoras.put(TipoFrete.EXP, new FreteExpresso());
        this.calculadoras.put(TipoFrete.PAD, new FretePadrao());
        this.calculadoras.put(TipoFrete.ECO, new FreteEconomico());
    }

    public String gerarEtiqueta(Entrega entrega) {
        CalculadoraFrete calculadora = getCalculadora(entrega.getTipoFrete());
        double valorFrete = calculadora.calcular(entrega);
        return String.format("Destinatário: %s\nEndereço: %s\nValor do Frete: R$%.2f",
                entrega.getDestinatario(), entrega.getEndereco(), valorFrete);
    }

    public String gerarResumoPedido(Entrega entrega) {
        CalculadoraFrete calculadora = getCalculadora(entrega.getTipoFrete());
        double valorFrete = calculadora.calcular(entrega);
        return String.format("Pedido para %s com frete tipo %s no valor de R$%.2f",
                entrega.getDestinatario(), entrega.getTipoFrete().getDescricao(), valorFrete);
    }

    private CalculadoraFrete getCalculadora(TipoFrete tipo) {
        CalculadoraFrete calculadora = calculadoras.get(tipo);
        if (calculadora == null) {
            throw new IllegalArgumentException("Tipo de frete desconhecido: " + tipo);
        }
        return calculadora;
    }
}
