package plataformas.android;

import componentes.Janela;

public class JanelaAndroid implements Janela {

    @Override
    public void renderizar() {
        System.out.println("[Android] Renderizando janela (Activity) no estilo Android.");
    }

    @Override
    public void fechar() {
        System.out.println("[Android] Fechando Activity.");
    }
}
