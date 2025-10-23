public class BridgeDemo {
    public static void main(String[] args) {
        Dispositivo tv = new TV();
        ControleRemoto controleTV = new ControleBasico(tv);

        controleTV.ligar();
        controleTV.aumentarVolume();
        controleTV.desligar();

        System.out.println("----");

        Dispositivo radio = new Radio();
        ControleRemoto controleRadio = new ControleBasico(radio);

        controleRadio.ligar();
        controleRadio.diminuirVolume();
        controleRadio.desligar();
    }
}
