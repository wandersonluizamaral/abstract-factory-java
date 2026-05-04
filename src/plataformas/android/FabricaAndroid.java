package plataformas.android;

import componentes.Botao;
import componentes.CampoTexto;
import componentes.Janela;
import fabricas.FabricaComponentes;

public class FabricaAndroid implements FabricaComponentes {

    @Override
    public Botao criarBotao() {
        return new BotaoAndroid();
    }

    @Override
    public CampoTexto criarCampoTexto() {
        return new CampoTextoAndroid();
    }

    @Override
    public Janela criarJanela() {
        return new JanelaAndroid();
    }
}
