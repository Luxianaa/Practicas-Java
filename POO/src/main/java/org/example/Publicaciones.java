package org.example;

import java.util.ArrayList;

abstract class Publicacion{
    String titulo;
    String autor;
    public Publicacion(String titulo, String autor){
        this.titulo= titulo;
        this.autor = autor;
    }
    public void mostrartInfo(){
        System.out.println(" Esta es la publica de " + titulo + " Del autor " + autor );
    }
}

class Libro extends Publicacion{
    int nroPag;
    public Libro(String titulo, String autor, int nroPag){
        super(titulo,autor);
        this.nroPag = nroPag;
    }
    @Override
    public void  mostrartInfo(){
        super.mostrartInfo();
        System.out.println("El libro contiene " + nroPag + "de paginas" );
    }

}

class Revista extends Publicacion{
    String nroEd;
    public Revista(String titulo, String autor, String nroEd){
        super(titulo,autor);
        this.nroEd = nroEd;
    }
    @Override
    public void  mostrartInfo(){
        super.mostrartInfo();//!!!!!!!!!!!!!!!!!!!!!!!!!
        System.out.println("El nro de edicion de la revista es " + nroEd  );
    }

}
public class Publicaciones {
    public static void main(String[] args){
        ArrayList<Publicacion> publicaciones = new ArrayList<>();
        publicaciones.add(new Libro("El nombre de la Rosa","Umberto Eco", 400));
        publicaciones.add(new Revista("Tesoro Chuquisaqueno", "Svonko", "5ta"));

        for(Publicacion publicacion : publicaciones){
            publicacion.mostrartInfo();
        }

    }
}
