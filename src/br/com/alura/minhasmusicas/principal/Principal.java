package br.com.alura.minhasmusicas.principal;

import br.com.alura.modelos.MinhasPreferidas;
import br.com.alura.modelos.Musica;
import br.com.alura.modelos.Playlist;
import br.com.alura.modelos.Podcast;

public class Principal {
    public static void  main(String[] args){
        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo("Lose Control");
        minhaMusica.setCantor("Teddy Swims");

        for (int i = 0; i < 10000000; i++) {
            minhaMusica.reproduz();
        }

        for (int i = 0; i < 500000; i++) {
            minhaMusica.curte();
        }

        Podcast meuPodcast = new Podcast();
        meuPodcast.setTitulo("Ticaracaticast");
        meuPodcast.setApresentador("Bola e Carioca");

        for (int i = 0; i < 5000; i++) {
            meuPodcast.reproduz();
        }

        for (int i = 0; i < 1000; i++) {
            meuPodcast.curte();
        }

        Playlist playlist = new Playlist();
        playlist.setTitulo("Funk 2025 Atualizado");
        playlist.setAutor("Fock Music");
        playlist.setTamanhoEmMinutos(305);

        for (int i = 0; i < 10000; i++) {
            playlist.reproduz();
        }

        for (int i = 0; i < 5000; i++) {
            playlist.curte();
        }

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(playlist);
        preferidas.inclui(minhaMusica);
    }
}
