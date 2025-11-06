package hometheater;

public class Main {
    public static void main(String[] args) {
        // 1. Inicializa o subsistema
        Amplificador amp = new Amplificador();
        Projetor projetor = new Projetor();
        PlayerBluRay player = new PlayerBluRay();

        // 2. Cria a Facade com os componentes do subsistema
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(amp, projetor, player);

        // 3. Usa a interface simplificada
        homeTheater.assistirFilme("O Senhor dos Anéis");
        homeTheater.pararFilme();
    }
}