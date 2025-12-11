package org.example;

import java.util.ArrayList;

abstract class Vehiculo{
    String marca;
    String modelo;
    public Vehiculo(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }
    public void arrancar(){
        System.out.println("El vehiculo " + marca + " " + modelo +" arranca");
    }
}

class Coche extends Vehiculo{
    public Coche(String marca, String modelo){
        super(marca,modelo);
    }
    public void abrirMaletero(){
        System.out.println("El coche " + marca + " " + modelo + "abre su maletera");

    }
}
class Moto extends Vehiculo{
    public Moto(String marca, String modelo){
        super(marca,modelo);
    }
    public void hacerCaballito(){
        System.out.println("la moro " + marca + " " + modelo + " empieza a hacer caballito");

    }
}

public class Vehiculos {
    public static void main(String[] args) {
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();
        vehiculos.add(new Coche("Toyota", "Supra"));
        vehiculos.add(new Moto("Kawasaki", "Xtr3"));
        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.arrancar();
            if (vehiculo instanceof Coche) {
                ((Coche) vehiculo).abrirMaletero();
            } else if (vehiculo instanceof Moto) {
                ((Moto) vehiculo).hacerCaballito();
            }
        }
    }
}

