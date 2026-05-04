package fabricas;

import componentes.Botao;
import componentes.CampoTexto;
import componentes.Janela;

public interface FabricaComponentes {
    Botao criarBotao();
    CampoTexto criarCampoTexto();
    Janela criarJanela();
}
