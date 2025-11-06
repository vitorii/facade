package hometheater;

public class Amplificador {
    public void on() {
        System.out.println("Amplificador ligado");
    }

    public void off() {
        System.out.println("Amplificador desligado");
    }

    public void setVolume(int level) {
        System.out.println("Volume do amplificador ajustado para " + level);
    }
}