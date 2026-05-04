package plataformas.ios;

import componentes.Botao;
import componentes.CampoTexto;
import componentes.Janela;
import fabricas.FabricaComponentes;

public class FabricaIOS implements FabricaComponentes {

    @Override
    public Botao criarBotao() {
        return new BotaoIOS();
    }

    @Override
    public CampoTexto criarCampoTexto() {
        return new CampoTextoIOS();
    }

    @Override
    public Janela criarJanela() {
        return new JanelaIOS();
    }
}
