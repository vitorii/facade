package hometheater;

public class PlayerBluRay {
    public void on() {
        System.out.println("Player de Blu-ray ligado");
    }

    public void off() {
        System.out.println("Player de Blu-ray desligado");
    }

    public void play(String filme) {
        System.out.println("Reproduzindo filme: " + filme);
    }
}