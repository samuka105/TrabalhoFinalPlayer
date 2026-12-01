package src.test.java.player;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HistoricoReproducaoTest {

    Player player;
    Musica takeOnMe;
    Musica billieJean;
    HistoricoReproducao historico;

    @BeforeEach
    public void setUp() {
        takeOnMe = new Musica("Take On Me", "a-ha", 225);
        billieJean = new Musica("Billie Jean", "Michael Jackson", 294);

        player = Player.getInstancia();
        player.setModo(ModoReproducao.NORMAL);
        player.carregar(new Playlist("Anos 80").adicionar(takeOnMe).adicionar(billieJean));

        historico = new HistoricoReproducao();
        player.adicionarOuvinte(historico);
    }

    @Test
    public void testRegistrarMusica() {
        player.play();
        assertEquals(Arrays.asList(takeOnMe), historico.getOuvidas());
    }

    @Test
    public void testNaoRegistrarSemTocar() {
        player.pausar();
        player.proxima();
        assertTrue(historico.getOuvidas().isEmpty());
    }

    @Test
    public void testRegistrarProxima() {
        player.play();
        player.proxima();
        assertEquals(Arrays.asList(takeOnMe, billieJean), historico.getOuvidas());
    }

    @Test
    public void testPausarNaoRegistraDeNovo() {
        player.play();
        player.pausar();
        player.play();
        assertEquals(Arrays.asList(takeOnMe), historico.getOuvidas());
    }

    @Test
    public void testVariosOuvintes() {
        HistoricoReproducao outro = new HistoricoReproducao();
        player.adicionarOuvinte(outro);
        player.play();
        assertEquals(Arrays.asList(takeOnMe), historico.getOuvidas());
        assertEquals(Arrays.asList(takeOnMe), outro.getOuvidas());
    }
}
