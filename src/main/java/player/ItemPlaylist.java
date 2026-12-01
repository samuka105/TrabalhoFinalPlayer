package src.main.java.player;

public interface ItemPlaylist extends Iterable<Musica> {
    String getNome();
    int getDuracao(); // em segundos
    ItemPlaylist copiar();
}
