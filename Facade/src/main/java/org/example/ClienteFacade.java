package org.example;


import java.util.Scanner;

// Clases del sistema
class Luces {
    void encender() { System.out.println("Luces encendidas."); }
    void atenuar() { System.out.println("Luces atenuadas."); }
}

class Altavoces {
    void encender() { System.out.println("Altavoces encendidos."); }
    void subirVolumen() { System.out.println("Volumen alto."); }
}

class Proyector {
    void encender() { System.out.println("Proyector encendido."); }
    void reproducir() { System.out.println("Reproduciendo película."); }
}

class Facade{
    private Luces luces;
    private Altavoces altavoces;
    private Proyector proyector;

    public Facade(Luces luces, Altavoces altavoces, Proyector proyector){
        this.luces = luces;
        this.altavoces = altavoces;
        this.proyector = proyector;
    }
    public void activarModoCine(){
        System.out.println("Activando Modo Cine");
        luces.encender();
        luces.atenuar();
        altavoces.encender();
        altavoces.subirVolumen();
        proyector.encender();
        proyector.reproducir();
        System.out.println("Modo de Cine activo");
    }
    public void activarModoMusica(){
        System.out.println("Activando Modo Musica");
        altavoces.encender();
        altavoces.subirVolumen();
        System.out.println("Modo Musica activado");
    }

}
public class ClienteFacade {
    public static void main(String[] args) {
        Luces luces = new Luces();
        Altavoces altavoces = new Altavoces();
        Proyector proyector = new Proyector();

        Facade facade = new Facade(luces, altavoces, proyector);
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\nEscoja una opcion de Modo");
            System.out.println("1) Modo Cine");
            System.out.println("2) Modo Musica");
            System.out.println("0) Salir");

            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    facade.activarModoCine();
                    break;
                case "2":
                    facade.activarModoMusica();
                    break;
                case "0":
                    salir = true;
                    break;
            }
        }
    }
}