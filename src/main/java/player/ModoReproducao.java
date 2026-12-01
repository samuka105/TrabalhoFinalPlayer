package src.main.java.player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public enum ModoReproducao {

    NORMAL {
        public List<Musica> montarFila(ItemPlaylist item) {
            List<Musica> fila = new ArrayList<>();
            for (Musica m : item) {
                fila.add(m);
            }
            return fila;
        }
    },

    ALEATORIO {
        public List<Musica> montarFila(ItemPlaylist item) {
            List<Musica> fila = NORMAL.montarFila(item);
            Collections.shuffle(fila);
            return fila;
        }
    },

    CURTAS_PRIMEIRO {
        public List<Musica> montarFila(ItemPlaylist item) {
            List<Musica> fila = NORMAL.montarFila(item);
            fila.sort((a, b) -> a.getDuracao() - b.getDuracao());
            return fila;
        }
    };

    public abstract List<Musica> montarFila(ItemPlaylist item);
}
