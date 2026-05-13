package br.com.estudos.java.principal;

import br.com.estudos.java.modelos.Music;
import br.com.estudos.java.modelos.MyFavorites;
import br.com.estudos.java.modelos.Podcast;

public class Main {
    public static void main(String[] args) {
        Music minhaMusica = new Music();
        minhaMusica.setTitle("Forever");
        minhaMusica.setArtist("Kiss");

        for(int i = 0; i < 1000; i++){
            minhaMusica.reproduce();
        }
        for (int i = 0; i < 50; i++){
            minhaMusica.likes();
        }

        Podcast myPodcast = new Podcast();
        myPodcast.setTitle("Bolha Dev");
        myPodcast.setHost("Marcus Mendes");

        for(int i = 0; i < 5000; i++){
            myPodcast.reproduce();
        }
        for (int i = 0; i < 1000; i++){
            myPodcast.likes();
        }
        MyFavorites favorites = new MyFavorites();
        favorites.include(myPodcast);
        favorites.include(minhaMusica);
    }


}
