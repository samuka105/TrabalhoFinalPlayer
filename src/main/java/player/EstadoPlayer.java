package src.main.java.player;

public enum EstadoPlayer {

    PARADO {
        boolean play(Player p) {
            if (p.getMusicaAtual() == null) {
                return false; // nada carregado pra tocar
            }
            p.mudarEstado(TOCANDO);
            return true;
        }
    },

    TOCANDO {
        boolean pausar(Player p) {
            p.mudarEstado(PAUSADO);
            return true;
        }

        boolean parar(Player p) {
            p.voltarAoInicio();
            p.mudarEstado(PARADO);
            return true;
        }

        boolean proxima(Player p) {
            p.avancarFila();
            return true;
        }
    },

    PAUSADO {
        boolean play(Player p) {
            p.mudarEstado(TOCANDO);
            return true;
        }

        boolean parar(Player p) {
            p.voltarAoInicio();
            p.mudarEstado(PARADO);
            return true;
        }

        boolean proxima(Player p) {
            p.avancarFila();
            return true;
        }
    };

    // por padrao o botao nao faz nada
    boolean play(Player p) {
        return false;
    }

    boolean pausar(Player p) {
        return false;
    }

    boolean parar(Player p) {
        return false;
    }

    boolean proxima(Player p) {
        return false;
    }
}
