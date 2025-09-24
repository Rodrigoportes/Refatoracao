package br.com.infnet;
import br.com.infnet.entrega.Entrega;
import br.com.infnet.entrega.EtiquetaService;
import br.com.infnet.frete.TipoFrete;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EtiquetaServiceTest {

    private EtiquetaService etiquetaService;
    private Entrega entregaPadrao;
    private Entrega entregaExpresso;
    private Entrega entregaEconomico;

    @BeforeEach
    void setUp() {
        etiquetaService = new EtiquetaService();
        entregaPadrao = new Entrega("Rua B, 456", 10.0, "Maria", TipoFrete.PAD);
        entregaExpresso = new Entrega("Av. C, 789", 5.0, "José", TipoFrete.EXP);
        entregaEconomico = new Entrega("Estrada D, 101", 10.0, "Ana", TipoFrete.ECO);
    }

    @Test
    void deveGerarEtiquetaParaFretePadraoCorretamente() {
        String etiqueta = etiquetaService.gerarEtiqueta(entregaPadrao);
        String expected = "Destinatário: Maria\nEndereço: Rua B, 456\nValor do Frete: R$12,00";
        assertEquals(expected, etiqueta);
    }

    @Test
    void deveGerarEtiquetaParaFreteExpressoCorretamente() {
        String etiqueta = etiquetaService.gerarEtiqueta(entregaExpresso);
        String expected = "Destinatário: José\nEndereço: Av. C, 789\nValor do Frete: R$17,50";
        assertEquals(expected, etiqueta);
    }

    @Test
    void deveGerarEtiquetaParaFreteEconomicoCorretamente() {
        String etiqueta = etiquetaService.gerarEtiqueta(entregaEconomico);
        String expected = "Destinatário: Ana\nEndereço: Estrada D, 101\nValor do Frete: R$6,00";
        assertEquals(expected, etiqueta);
    }

    @Test
    void deveGerarResumoPedidoCorretamente() {
        String resumo = etiquetaService.gerarResumoPedido(entregaPadrao);
        String expected = "Pedido para Maria com frete tipo Padrão no valor de R$12,00";
        assertEquals(expected, resumo);
    }

    @Test
    void deveCalcularFreteEconomicoComValorMinimoZero() {
        Entrega entregaLeve = new Entrega("Rua Teste, 1", 1.0, "Cliente", TipoFrete.ECO);
        String resumo = etiquetaService.gerarResumoPedido(entregaLeve);
        String expected = "Pedido para Cliente com frete tipo Econômico no valor de R$0,00";
        assertEquals(expected, resumo);
    }
}