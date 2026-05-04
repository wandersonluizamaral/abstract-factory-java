package fabricas;

import componentes.Botao;
import componentes.CampoTexto;
import componentes.Janela;

public class Aplicativo {

    private Botao botao;
    private CampoTexto campoTexto;
    private Janela janela;

    public Aplicativo(FabricaComponentes fabrica) {
        this.botao = fabrica.criarBotao();
        this.campoTexto = fabrica.criarCampoTexto();
        this.janela = fabrica.criarJanela();
    }

    public void executar() {
        System.out.println("=== Renderizando componentes ===");
        janela.renderizar();
        botao.renderizar();
        campoTexto.renderizar();

        System.out.println();
        System.out.println("=== Interagindo com componentes ===");
        botao.clicar();
        campoTexto.digitarTexto("Ola, mundo!");
        janela.fechar();
    }
}
