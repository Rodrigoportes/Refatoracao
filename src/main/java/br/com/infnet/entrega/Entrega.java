package br.com.infnet.entrega;
import br.com.infnet.frete.TipoFrete;

public final class Entrega {

    private final String endereco;
    private final double peso;
    private final String destinatario;
    private final TipoFrete tipoFrete;

    public Entrega(String endereco, double peso, String destinatario, TipoFrete tipoFrete) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser nulo ou vazio.");
        }
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new IllegalArgumentException("Destinatário não pode ser nulo ou vazio.");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("Peso deve ser um valor positivo.");
        }
        if (tipoFrete == null) {
            throw new IllegalArgumentException("Tipo de frete não pode ser nulo.");
        }

        this.endereco = endereco;
        this.peso = peso;
        this.destinatario = destinatario;
        this.tipoFrete = tipoFrete;
    }

    // Getters para os atributos

    public String getEndereco() {
        return endereco;
    }

    public double getPeso() {
        return peso;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public TipoFrete getTipoFrete() {
        return tipoFrete;
    }

}
