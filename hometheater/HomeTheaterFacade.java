package hometheater;

// A Fachada
public class HomeTheaterFacade {
    // Referências para todas as partes do subsistema
    private Amplificador amp;
    private Projetor projetor;
    private PlayerBluRay player;

    // Construtor que inicializa o subsistema
    public HomeTheaterFacade(Amplificador amp, Projetor projetor, PlayerBluRay player) {
        this.amp = amp;
        this.projetor = projetor;
        this.player = player;
    }

    // Método simplificado para assistir a um filme
    public void assistirFilme(String filme) {
        System.out.println("Iniciando preparação para assistir ao filme...");
        projetor.on();
        projetor.modoWideScreen();
        amp.on();
        amp.setVolume(10);
        player.on();
        player.play(filme);
    }

    // Método simplificado para parar o filme
    public void pararFilme() {
        System.out.println("\nDesligando o home theater...");
        player.off();
        amp.off();
        projetor.off();
    }
}