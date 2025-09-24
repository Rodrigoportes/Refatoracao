package br.com.infnet;

import br.com.infnet.entrega.Entrega;
import br.com.infnet.frete.TipoFrete;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaTest {

    @Test
    void deveCriarEntregaComDadosValidos() {
        assertDoesNotThrow(() -> new Entrega("Rua A, 123", 5.0, "João", TipoFrete.PAD));
    }

    @Test
    void deveLancarExcecaoQuandoEnderecoNulo() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Entrega(null, 5.0, "João", TipoFrete.PAD);
        });
        assertEquals("Endereço não pode ser nulo ou vazio.", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoPesoNegativo() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Entrega("Rua A, 123", -5.0, "João", TipoFrete.PAD);
        });
        assertEquals("Peso deve ser um valor positivo.", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoTipoFreteNulo() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Entrega("Rua A, 123", 5.0, "João", null);
        });
        assertEquals("Tipo de frete não pode ser nulo.", exception.getMessage());
    }
}
