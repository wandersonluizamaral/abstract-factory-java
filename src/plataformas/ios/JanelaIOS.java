package plataformas.ios;

import componentes.Janela;

public class JanelaIOS implements Janela {

    @Override
    public void renderizar() {
        System.out.println("[iOS] Renderizando janela (UIWindow) no estilo iOS.");
    }

    @Override
    public void fechar() {
        System.out.println("[iOS] Fechando UIWindow.");
    }
}
