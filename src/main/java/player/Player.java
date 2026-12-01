package src.main.java.player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {

    private static Player instancia;

    private List<Musica> fila = new ArrayList<>();
    private int posicao = 0;
    private EstadoPlayer estado = EstadoPlayer.PARADO;
    private ModoReproducao modo = ModoReproducao.NORMAL;
    private List<OuvintePlayer> ouvintes = new ArrayList<>();

    private Player() {
    }

    public static Player getInstancia() {
        if (instancia == null) {
            instancia = new Player();
        }
        return instancia;
    }

    public void carregar(ItemPlaylist item) {
        fila = modo.montarFila(item);
        posicao = 0;
        mudarEstado(EstadoPlayer.PARADO);
    }

    public void setModo(ModoReproducao modo) {
        this.modo = modo;
    }

    public boolean play() {
        return estado.play(this);
    }

    public boolean pausar() {
        return estado.pausar(this);
    }

    public boolean parar() {
        return estado.parar(this);
    }

    public boolean proxima() {
        return estado.proxima(this);
    }

    public PontoRetomada salvarPonto() {
        return new PontoRetomada(fila, posicao, modo);
    }

    public void retomar(PontoRetomada ponto) {
        fila = new ArrayList<>(ponto.getFila());
        posicao = ponto.getPosicao();
        modo = ponto.getModo();
        mudarEstado(EstadoPlayer.PAUSADO);
    }

    public void adicionarOuvinte(OuvintePlayer ouvinte) {
        ouvintes.add(ouvinte);
    }


    void mudarEstado(EstadoPlayer novo) {
        estado = novo;
        avisar();
    }

    void avancarFila() {
        posicao++;
        if (posicao >= fila.size()) {
            posicao = 0;
            mudarEstado(EstadoPlayer.PARADO); // acabou a fila
        } else {
            avisar();
        }
    }

    void voltarAoInicio() {
        posicao = 0;
    }

    private void avisar() {
        for (OuvintePlayer o : ouvintes) {
            o.playerAtualizou(this);
        }
    }

    public EstadoPlayer getEstado() {
        return estado;
    }

    public ModoReproducao getModo() {
        return modo;
    }

    public Musica getMusicaAtual() {
        if (fila.isEmpty()) {
            return null;
        }
        return fila.get(posicao);
    }

    public List<Musica> getFila() {
        return Collections.unmodifiableList(new ArrayList<>(fila));
    }
}
