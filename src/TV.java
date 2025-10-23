public class TV implements Dispositivo {
    private boolean ligado = false;
    private int volume = 30;

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("TV ligada");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("TV desligada");
    }

    @Override
    public void ajustarVolume(int nivel) {
        volume = nivel;
        System.out.println("Volume da TV ajustado para " + volume);
    }

    @Override
    public boolean estaLigado() {
        return ligado;
    }
}