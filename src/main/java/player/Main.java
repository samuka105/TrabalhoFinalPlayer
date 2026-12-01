package src.main.java.player;

public class Main {

    public static void main(String[] args) {
        Playlist rock = new Playlist("Rock nacional")
                .adicionar(new Musica("Tempo Perdido", "Legiao Urbana", 302))
                .adicionar(new Musica("Pro Dia Nascer Feliz", "Barao Vermelho", 214))
                .adicionar(new Musica("Lanterna dos Afogados", "Paralamas", 199));

        Playlist anos80 = new Playlist("Anos 80")
                .adicionar(new Musica("Take On Me", "a-ha", 225))
                .adicionar(new Musica("Billie Jean", "Michael Jackson", 294));

        Playlist academia = new Playlist("Academia")
                .adicionar(rock)
                .adicionar(anos80)
                .adicionar(new Musica("Eye of the Tiger", "Survivor", 246));

        System.out.println("Playlist " + academia.getNome() + " - " + academia.quantidadeMusicas()
                + " musicas, " + Musica.tempo(academia.getDuracao()));
        for (Musica m : academia) {
            System.out.println("   " + m);
        }

        // a corrida comeca igual a academia
        Playlist corrida = academia.copiar();
        corrida.setNome("Corrida");
        corrida.adicionar(new Musica("Run to the Hills", "Iron Maiden", 233));

        rock.adicionar(new Musica("Primeiros Erros", "Capital Inicial", 258));

        System.out.println();
        System.out.println("Depois de mexer nas duas:");
        System.out.println("   Academia tem Primeiros Erros? " + tem(academia, "Primeiros Erros")
                + " | tem Run to the Hills? " + tem(academia, "Run to the Hills"));
        System.out.println("   Corrida  tem Primeiros Erros? " + tem(corrida, "Primeiros Erros")
                + " | tem Run to the Hills? " + tem(corrida, "Run to the Hills"));

        System.out.println();
        Player player = Player.getInstancia();
        HistoricoReproducao historico = new HistoricoReproducao();
        player.adicionarOuvinte(historico);
        player.adicionarOuvinte(p -> System.out.println("   [tela] " + p.getEstado() + " | " + p.getMusicaAtual()));

        if (!player.play()) {
            System.out.println("   (nada carregado pra tocar)");
        }
        if (!player.pausar()) {
            System.out.println("   (pause com o player parado nao faz nada)");
        }
        player.carregar(academia);
        player.play();
        player.proxima();
        player.pausar();

        // botao do fone de ouvido
        Player.getInstancia().play();
        player.proxima();

        System.out.println();
        System.out.println("Abriu um podcast no meio da playlist...");
        PontoRetomada ponto = player.salvarPonto();
        player.carregar(new Musica("Podcast ep. 42", "Nerdcast", 3600));
        player.play();
        player.parar();

        System.out.println("Voltando pra playlist (" + ponto.getDescricao() + "):");
        player.retomar(ponto);
        player.play();

        System.out.println();
        System.out.println("Corrida com as mais curtas primeiro:");
        player.setModo(ModoReproducao.CURTAS_PRIMEIRO);
        player.carregar(corrida);
        for (Musica m : player.getFila()) {
            System.out.println("   " + m);
        }
        player.play();
        player.proxima();

        System.out.println();
        System.out.println("Ouvidas recentemente:");
        for (Musica m : historico.getOuvidas()) {
            System.out.println("   " + m.getNome());
        }
    }

    private static boolean tem(Playlist playlist, String titulo) {
        for (Musica m : playlist) {
            if (m.getNome().startsWith(titulo)) {
                return true;
            }
        }
        return false;
    }
}
