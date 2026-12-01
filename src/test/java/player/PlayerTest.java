package src.test.java.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    Player player;
    Musica tempoPerdido;
    Musica lanterna;
    Musica eyeOfTheTiger;
    Playlist playlist;

    @BeforeEach
    public void setUp() {
        tempoPerdido = new Musica("Tempo Perdido", "Legiao Urbana", 302);
        lanterna = new Musica("Lanterna dos Afogados", "Paralamas", 199);
        eyeOfTheTiger = new Musica("Eye of the Tiger", "Survivor", 246);
        playlist = new Playlist("Academia").adicionar(tempoPerdido).adicionar(lanterna).adicionar(eyeOfTheTiger);

        // o player e sempre o mesmo, entao carrega a playlist de novo antes de cada teste
        player = Player.getInstancia();
        player.setModo(ModoReproducao.NORMAL);
        player.carregar(playlist);
    }

    @Test
    public void testSingleton() {
        Player a = Player.getInstancia();
        Player b = Player.getInstancia();
        assertSame(a, b);
    }

    @Test
    public void testCarregar() {
        assertEquals(EstadoPlayer.PARADO, player.getEstado());
        assertEquals(tempoPerdido, player.getMusicaAtual());
    }

    @Test
    public void testPlaySemMusica() {
        player.carregar(new Playlist("Vazia"));
        assertFalse(player.play());
        assertEquals(EstadoPlayer.PARADO, player.getEstado());
    }

    @Test
    public void testPlay() {
        assertTrue(player.play());
        assertEquals(EstadoPlayer.TOCANDO, player.getEstado());
    }

    @Test
    public void testPlayTocando() {
        player.play();
        assertFalse(player.play());
    }

    @Test
    public void testPausarParado() {
        assertFalse(player.pausar());
        assertEquals(EstadoPlayer.PARADO, player.getEstado());
    }

    @Test
    public void testPausar() {
        player.play();
        assertTrue(player.pausar());
        assertEquals(EstadoPlayer.PAUSADO, player.getEstado());
    }

    @Test
    public void testVoltarDoPause() {
        player.play();
        player.proxima();
        player.pausar();
        assertTrue(player.play());
        assertEquals(lanterna, player.getMusicaAtual());
    }

    @Test
    public void testProximaParado() {
        assertFalse(player.proxima());
        assertEquals(tempoPerdido, player.getMusicaAtual());
    }

    @Test
    public void testProxima() {
        player.play();
        assertTrue(player.proxima());
        assertEquals(lanterna, player.getMusicaAtual());
    }

    @Test
    public void testParar() {
        player.play();
        player.proxima();
        assertTrue(player.parar());
        assertEquals(EstadoPlayer.PARADO, player.getEstado());
        assertEquals(tempoPerdido, player.getMusicaAtual());
    }

    @Test
    public void testFimDaFila() {
        player.play();
        player.proxima();
        player.proxima();
        player.proxima();
        assertEquals(EstadoPlayer.PARADO, player.getEstado());
        assertEquals(tempoPerdido, player.getMusicaAtual());
    }

    @Test
    public void testModoNormal() {
        assertEquals(Arrays.asList(tempoPerdido, lanterna, eyeOfTheTiger), ModoReproducao.NORMAL.montarFila(playlist));
    }

    @Test
    public void testModoCurtasPrimeiro() {
        assertEquals(Arrays.asList(lanterna, eyeOfTheTiger, tempoPerdido), ModoReproducao.CURTAS_PRIMEIRO.montarFila(playlist));
    }

    @Test
    public void testModoAleatorio() {
        List<Musica> fila = ModoReproducao.ALEATORIO.montarFila(playlist);
        assertEquals(3, fila.size());
        assertTrue(fila.containsAll(Arrays.asList(tempoPerdido, lanterna, eyeOfTheTiger)));
    }

    @Test
    public void testCarregarComModo() {
        player.setModo(ModoReproducao.CURTAS_PRIMEIRO);
        player.carregar(playlist);
        assertEquals(lanterna, player.getMusicaAtual());
    }

    @Test
    public void testRetomar() {
        player.play();
        player.proxima();
        PontoRetomada ponto = player.salvarPonto();
        player.carregar(new Musica("Podcast ep. 42", "Nerdcast", 3600));
        player.play();
        player.retomar(ponto);
        assertEquals(lanterna, player.getMusicaAtual());
        assertEquals(EstadoPlayer.PAUSADO, player.getEstado());
        assertEquals("musica 2 de 3", ponto.getDescricao());
    }

    @Test
    public void testRetomarComModo() {
        player.setModo(ModoReproducao.CURTAS_PRIMEIRO);
        player.carregar(playlist);
        PontoRetomada ponto = player.salvarPonto();
        player.setModo(ModoReproducao.NORMAL);
        player.carregar(lanterna);
        player.retomar(ponto);
        assertEquals(ModoReproducao.CURTAS_PRIMEIRO, player.getModo());
        assertEquals(Arrays.asList(lanterna, eyeOfTheTiger, tempoPerdido), player.getFila());
    }

    @Test
    public void testPontoNaoMuda() {
        PontoRetomada ponto = player.salvarPonto();
        player.play();
        player.proxima();
        assertEquals("musica 1 de 3", ponto.getDescricao());
    }
}
