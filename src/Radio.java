public class Radio implements Dispositivo {
    private boolean ligado = false;
    private int volume = 20;

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Rádio ligado");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Rádio desligado");
    }

    @Override
    public void ajustarVolume(int nivel) {
        volume = nivel;
        System.out.println("Volume do Rádio ajustado para " + volume);
    }

    @Override
    public boolean estaLigado() {
        return ligado;
    }
}
