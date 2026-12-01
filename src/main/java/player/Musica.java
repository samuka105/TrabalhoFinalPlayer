package src.main.java.player;

import java.util.Collections;
import java.util.Iterator;

public class Musica implements ItemPlaylist {

    private final String titulo;
    private final String artista;
    private final int duracao;

    public Musica(String titulo, String artista, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getNome() {
        return titulo + " - " + artista;
    }

    public int getDuracao() {
        return duracao;
    }


    public Iterator<Musica> iterator() {
        return Collections.singletonList(this).iterator();
    }


    public ItemPlaylist copiar() {
        return this;
    }

    public static String tempo(int segundos) {
        return String.format("%d:%02d", segundos / 60, segundos % 60);
    }

    @Override
    public String toString() {
        return getNome() + " (" + tempo(duracao) + ")";
    }
}
