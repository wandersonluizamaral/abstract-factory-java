package plataformas.android;

import componentes.CampoTexto;

public class CampoTextoAndroid implements CampoTexto {

    @Override
    public void renderizar() {
        System.out.println("[Android] Renderizando campo de texto com estilo Material Design.");
    }

    @Override
    public void digitarTexto(String texto) {
        System.out.println("[Android] Texto digitado no campo: " + texto);
    }
}
