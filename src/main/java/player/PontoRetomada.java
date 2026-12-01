package src.main.java.player;

import java.util.ArrayList;
import java.util.List;

public class PontoRetomada {

    private final List<Musica> fila;
    private final int posicao;
    private final ModoReproducao modo;

    PontoRetomada(List<Musica> fila, int posicao, ModoReproducao modo) {
        this.fila = new ArrayList<>(fila);
        this.posicao = posicao;
        this.modo = modo;
    }


    List<Musica> getFila() {
        return fila;
    }

    int getPosicao() {
        return posicao;
    }

    ModoReproducao getModo() {
        return modo;
    }

    public String getDescricao() {
        return "musica " + (posicao + 1) + " de " + fila.size();
    }
}
