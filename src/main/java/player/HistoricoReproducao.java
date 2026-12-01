package src.main.java.player;

import java.util.ArrayList;
import java.util.List;

public class HistoricoReproducao implements OuvintePlayer {

    private List<Musica> ouvidas = new ArrayList<>();

    public void playerAtualizou(Player player) {
        if (player.getEstado() != EstadoPlayer.TOCANDO) {
            return;
        }
        Musica atual = player.getMusicaAtual();

        if (ouvidas.isEmpty() || ouvidas.get(ouvidas.size() - 1) != atual) {
            ouvidas.add(atual);
        }
    }

    public List<Musica> getOuvidas() {
        return ouvidas;
    }
}
