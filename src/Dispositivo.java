// Interface Implementor
public interface Dispositivo {
    void ligar();
    void desligar();
    void ajustarVolume(int nivel);
    boolean estaLigado();
}