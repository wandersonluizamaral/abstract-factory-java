package plataformas.ios;

import componentes.CampoTexto;

public class CampoTextoIOS implements CampoTexto {

    @Override
    public void renderizar() {
        System.out.println("[iOS] Renderizando campo de texto com estilo UIKit.");
    }

    @Override
    public void digitarTexto(String texto) {
        System.out.println("[iOS] Texto digitado no campo: " + texto);
    }
}
