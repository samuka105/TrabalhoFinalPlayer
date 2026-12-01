package src.test.java.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlaylistTest {

    Musica tempoPerdido;
    Musica lanterna;
    Musica eyeOfTheTiger;
    Playlist rock;
    Playlist academia;

    @BeforeEach
    public void setUp() {
        tempoPerdido = new Musica("Tempo Perdido", "Legiao Urbana", 302);
        lanterna = new Musica("Lanterna dos Afogados", "Paralamas", 199);
        eyeOfTheTiger = new Musica("Eye of the Tiger", "Survivor", 246);
        rock = new Playlist("Rock nacional").adicionar(tempoPerdido).adicionar(lanterna);
        academia = new Playlist("Academia").adicionar(rock).adicionar(eyeOfTheTiger);
    }

    private List<Musica> musicas(ItemPlaylist item) {
        List<Musica> lista = new ArrayList<>();
        for (Musica m : item) {
            lista.add(m);
        }
        return lista;
    }

    @Test
    public void testDuracao() {
        assertEquals(501, rock.getDuracao());
        assertEquals(747, academia.getDuracao());
    }

    @Test
    public void testPercorrerPlaylistDentroDePlaylist() {
        assertEquals(Arrays.asList(tempoPerdido, lanterna, eyeOfTheTiger), musicas(academia));
        assertEquals(3, academia.quantidadeMusicas());
    }

    @Test
    public void testPlaylistVazia() {
        Playlist vazia = new Playlist("Vazia");
        assertEquals(0, vazia.getDuracao());
        assertEquals(0, vazia.quantidadeMusicas());
    }

    @Test
    public void testMusicaSozinha() {
        assertEquals(Arrays.asList(lanterna), musicas(lanterna));
    }

    @Test
    public void testAdicionarNaPlaylistDeDentro() {
        rock.adicionar(new Musica("Primeiros Erros", "Capital Inicial", 258));
        assertEquals(4, academia.quantidadeMusicas());
    }

    @Test
    public void testCopiar() {
        Playlist copia = academia.copiar();
        assertNotSame(academia, copia);
        assertEquals("Academia", copia.getNome());
        assertEquals(musicas(academia), musicas(copia));
    }

    @Test
    public void testCopiaNaoMudaComOriginal() {
        Playlist copia = academia.copiar();
        rock.adicionar(new Musica("Primeiros Erros", "Capital Inicial", 258));
        assertEquals(4, academia.quantidadeMusicas());
        assertEquals(3, copia.quantidadeMusicas());
    }

    @Test
    public void testOriginalNaoMudaComCopia() {
        Playlist copia = academia.copiar();
        copia.setNome("Corrida");
        copia.adicionar(new Musica("Run to the Hills", "Iron Maiden", 233));
        assertEquals("Academia", academia.getNome());
        assertEquals(3, academia.quantidadeMusicas());
    }

    @Test
    public void testTempo() {
        assertEquals("5:02", Musica.tempo(302));
        assertEquals("60:00", Musica.tempo(3600));
    }
}
