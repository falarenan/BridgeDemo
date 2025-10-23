public class ControleBasico extends ControleRemoto {

    public ControleBasico(Dispositivo dispositivo) {
        super(dispositivo);
    }

    @Override
    public void ligar() {
        dispositivo.ligar();
    }

    @Override
    public void desligar() {
        dispositivo.desligar();
    }

    @Override
    public void aumentarVolume() {
        System.out.println("Aumentando volume pelo controle básico...");
        dispositivo.ajustarVolume(50);
    }

    @Override
    public void diminuirVolume() {
        System.out.println("Diminuindo volume pelo controle básico...");
        dispositivo.ajustarVolume(10);
    }
}
