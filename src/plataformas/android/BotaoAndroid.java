package plataformas.android;

import componentes.Botao;

public class BotaoAndroid implements Botao {

    @Override
    public void renderizar() {
        System.out.println("[Android] Renderizando botao no estilo Material Design.");
    }

    @Override
    public void clicar() {
        System.out.println("[Android] Botao clicado com efeito ripple.");
    }
}
