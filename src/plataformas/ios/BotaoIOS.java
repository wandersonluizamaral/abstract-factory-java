package plataformas.ios;

import componentes.Botao;

public class BotaoIOS implements Botao {

    @Override
    public void renderizar() {
        System.out.println("[iOS] Renderizando botao no estilo UIKit.");
    }

    @Override
    public void clicar() {
        System.out.println("[iOS] Botao clicado com animacao suave do iOS.");
    }
}
