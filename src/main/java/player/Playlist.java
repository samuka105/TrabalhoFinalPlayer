package src.main.java.player;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Playlist implements ItemPlaylist {

    private String nome;
    private List<ItemPlaylist> itens = new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome;
    }

    public Playlist adicionar(ItemPlaylist item) {
        itens.add(item);
        return this;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDuracao() {
        int total = 0;
        for (ItemPlaylist item : itens) {
            total += item.getDuracao();
        }
        return total;
    }

    public int quantidadeMusicas() {
        int qtd = 0;
        for (Musica m : this) {
            qtd++;
        }
        return qtd;
    }


    public Iterator<Musica> iterator() {
        List<Musica> musicas = new ArrayList<>();
        for (ItemPlaylist item : itens) {
            for (Musica m : item) {
                musicas.add(m);
            }
        }
        return musicas.iterator();
    }

    public Playlist copiar() {
        Playlist copia = new Playlist(nome);
        for (ItemPlaylist item : itens) {
            copia.itens.add(item.copiar());
        }
        return copia;
    }
}
