package br.com.estudos.java.modelos;

public class Audio {
    private String title;
    private String artista;
    private int duracion;
    private int totalreproductions;
    private int like;
    private int classification;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getArtista() {
            return artista;
        }

        public int getDuracion() {
            return duracion;
        }

        public int getTotalreproductions() {
            return totalreproductions;
        }

        public int getLike() {
            return like;
        }

        public int getClassification() {
            return classification;
        }
        public void likes(){
            this.like++;
        }
        public void reproduce(){
            this.totalreproductions++;
        }
}
