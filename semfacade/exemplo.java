// Sem o Facade, o código cliente seria assim:
Amplificador amp = new Amplificador();
Projetor proj = new Projetor();
PlayerBluRay player = new PlayerBluRay();

System.out.println("Preparando para assistir ao filme...");
proj.on();
proj.modoWideScreen();
amp.on();
amp.setVolume(10);
player.on();
player.play("O Senhor dos Anéis");