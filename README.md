# Player de música

Trabalho final da disciplina Aspectos Avançados em Engenharia de Software. É um player de música
simples, rodando no console, com playlists que podem ter outras playlists dentro, modos de
reprodução, botões de play, pause, stop e próxima, histórico do que foi ouvido e a opção de voltar
para onde parou.

## Padrões utilizados

| Padrão | Onde | Para quê |
|---|---|---|
| Composite | `ItemPlaylist`, `Musica`, `Playlist` | Playlist pode ter músicas e outras playlists |
| Iterator | `Playlist.iterator()`, `Musica.iterator()` | Percorrer todas as músicas com um `for`, mesmo as das playlists de dentro |
| Prototype | `copiar()` | Duplicar uma playlist sem alterar a original |
| Strategy | `ModoReproducao` | Montar a fila em ordem normal, aleatória ou com as mais curtas primeiro |
| State | `EstadoPlayer` | Cada botão faz uma coisa diferente com o player parado, tocando ou pausado |
| Observer | `OuvintePlayer`, `HistoricoReproducao` | Avisar a tela e o histórico quando o player muda |
| Singleton | `Player.getInstancia()` | Tela, fone de ouvido e histórico usam o mesmo player |
| Memento | `PontoRetomada` | Guardar onde parou e voltar depois, por exemplo depois de ouvir um podcast |

