package org.example;


enum TipoNave {
    kamikaze,
    ligera,
    pesada
}
abstract class NaveEnemiga {
    protected String nombre;
    protected  int vida;
    protected int velocidad;

    public  void mostrarInfo(){
        System.out.println(" El nombre de la nave es : " + nombre + " tiene una velocidad " + velocidad + " Esta con " + vida + " de vida " );

    }
    public abstract  void atack(); //heredara
    public void dote(){};
}
class NaveLigera extends NaveEnemiga{
    public NaveLigera(){
        nombre = "Nave Ligera";
        vida = 3;
        velocidad = 100;
    }

    @Override
    public void atack() {
        System.out.println( nombre + " esta atacando ");

    }

    public void alzarVuelo(){
        System.out.println(" Este es un emtodo propio de la nave "+ nombre);
    }
    @Override
    public void dote(){
        alzarVuelo();
    }
}
class NavePesada extends NaveEnemiga{
    private int peso ;
    public NavePesada(){
        peso = 200;
        nombre = "Heavy Metal";
        vida = 3 ;
        velocidad = 30;
    }

    @Override
    public void atack() {
        System.out.println( nombre + " esta atacando ");
    }

    public void  MostrarPeso(){
        System.out.println("La nave " + nombre + " pesa : " + peso);
    }
    @Override
    public void dote(){
        MostrarPeso();
    }
}
class NaveKamikaze extends NaveEnemiga{
    private  String color;
    public  NaveKamikaze(){
        nombre = "Kamikaze";
        vida = 6;
        velocidad = 200;
        color = "Rosita";
    }
    @Override
    public void atack(){
        System.out.println(nombre + " esta atacando");
    }
    public void MostrarVuelo(){
        System.out.println("El vuelo es de color purpura");
    }

    @Override
    public void dote() {
        MostrarVuelo();
    }
}
abstract class NaveFactory{
    public  abstract NaveEnemiga crearNave();
}
/// concretes
class NaveLigeraFacto extends NaveFactory{
    @Override
    public NaveEnemiga crearNave(){
        return  new NaveLigera();
    }
}
class NavePesadaFacto extends NaveFactory{
    @Override
    public  NaveEnemiga crearNave(){
        return new NavePesada();
    }
}
class NaveKamikazeFacto extends  NaveFactory{
    @Override
    public NaveEnemiga crearNave(){
        return  new NaveKamikaze();
    }
}

public class Main{
    public static void main (String[] args){
        NaveFactory factory;
        factory = new NaveLigeraFacto();
        NaveEnemiga naveLigera = factory.crearNave();
        naveLigera.atack();
        naveLigera.mostrarInfo();
        naveLigera.dote();
        System.out.println("-----------------------------------------" );
        factory = new NavePesadaFacto();
        NaveEnemiga navePesada = factory.crearNave();
        navePesada.atack();
        navePesada.mostrarInfo();
        navePesada.dote();
        System.out.println("-----------------------------------------" );
        factory = new NaveKamikazeFacto();
        NaveEnemiga naveKami = factory.crearNave();
        naveKami.atack();
        naveKami.mostrarInfo();
        naveKami.dote();
    }
}
