package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Persona {
    String nombre;
    String apellido;
    int edad;
    String genero;
    public Persona(String nombre, String apellido,int edad,String genero){ //inicializar los atributo de la clase Perosna
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.genero = genero;
    }
    public void setInformacion(){
        System.out.println("Los datos de la persona son:");
        System.out.println("Su Nombre: " + nombre);
        System.out.println("Su Apellido: " + apellido);
        System.out.println("Su edad: " + edad);
        System.out.println("Su Genero: " + genero);
    }

    public static void main(String[] args) {
        Persona persona1 = new Persona("Mario", "Gonzales",23, "Masculino");
        Persona persona2 = new Persona("Luchita", "Salinas",20, "Femenino");
        persona1.setInformacion();
        persona2.setInformacion();




    }
}