public abstract class ControleRemoto {
    protected Dispositivo dispositivo;

    protected ControleRemoto(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }

    public abstract void ligar();
    public abstract void desligar();
    public abstract void aumentarVolume();
    public abstract void diminuirVolume();
}
