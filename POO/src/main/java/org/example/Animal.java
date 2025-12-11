package org.example;


public class Animal{
    void comer(){
        System.out.println("El animal come");
    }
    void dormir(){
        System.out.println("El animal duerme");
    }
}
class Perro extends Animal {
    void ladrar(){
        System.out.println("El perro ladra");
    }
}
class Gato extends Animal {
    void maullar(){
        System.out.println("El gato maulla");

    }
}
 class Main{
    public static void main(String[] args) {
        Perro p = new Perro();
        p.comer();
        p.dormir();
        p.ladrar();
        Gato c = new Gato();
        c.comer();
        c.dormir();
        c.maullar();
    }
}
