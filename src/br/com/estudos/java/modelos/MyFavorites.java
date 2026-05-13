package br.com.estudos.java.modelos;

public class MyFavorites {

    public void include(Audio audio) {
        if(audio.getClassification() >=9 ){

            System.out.println(audio.getTitle() + " É considerado um sucesso absoluto");
        } else{
            System.out.println(audio.getTitle() + " Essa é boa e está bombando");
        }

    }
}
