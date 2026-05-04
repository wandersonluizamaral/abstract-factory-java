import fabricas.Aplicativo;
import fabricas.FabricaComponentes;
import plataformas.android.FabricaAndroid;
import plataformas.ios.FabricaIOS;

public class Main {

    public static void main(String[] args) {

        String plataforma;

        if (args.length > 0) {
            plataforma = args[0].toLowerCase();
        } else {
            plataforma = "android";
        }

        FabricaComponentes fabrica;

        switch (plataforma) {
            case "ios":
                System.out.println(">>> Plataforma selecionada: iOS");
                System.out.println();
                fabrica = new FabricaIOS();
                break;
            case "android":
                System.out.println(">>> Plataforma selecionada: Android");
                System.out.println();
                fabrica = new FabricaAndroid();
                break;
            default:
                System.out.println("Plataforma desconhecida: " + plataforma);
                System.out.println("Use: java Main android  OU  java Main ios");
                return;
        }

        Aplicativo app = new Aplicativo(fabrica);
        app.executar();
    }
}
