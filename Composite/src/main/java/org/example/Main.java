package org.example;
import java.util.*;

// 1) Componente
interface ComponenteOrganigrama {
    void mostrarInfo();
}

// 2) Hoja
class Empleado implements ComponenteOrganigrama {
    private final String nombre;
    private final String puesto;

    public Empleado(String nombre, String puesto) {
        this.nombre = nombre; this.puesto = puesto;
    }
    @Override public void mostrarInfo() {
        System.out.println("- Empleado: " + nombre + " (" + puesto + ")");
    }
}

// 3) Compuesto
class Departamento implements ComponenteOrganigrama {
    private final String nombre;
    private final List<ComponenteOrganigrama> hijos = new ArrayList<>();

    public Departamento(String nombre) { this.nombre = nombre; }

    public void agregar(ComponenteOrganigrama c) { hijos.add(c); }
    public void eliminar(ComponenteOrganigrama c) { hijos.remove(c); }

    @Override public void mostrarInfo() { mostrarInfo(0); }

    // helper para indentar (no forma parte de la interfaz)
    private void mostrarInfo(int nivel) {
        String indent = "  ".repeat(nivel);
        System.out.println(indent + "Departamento: " + nombre);
        for (ComponenteOrganigrama c : hijos) {
            if (c instanceof Departamento d) d.mostrarInfo(nivel + 1);
            else {
                System.out.print(indent + "  ");
                c.mostrarInfo();
            }
        }
    }
}

// 4) Cliente
public class Main {
    public static void main(String[] args) {
        // Sub-árbol de TI
        Departamento ti = new Departamento("Tecnología");
        ti.agregar(new Empleado("Ana", "Dev Backend"));
        ti.agregar(new Empleado("Luis", "Dev Frontend"));

        // Sub-árbol de Ventas con sub-departamento
        Departamento ventas = new Departamento("Ventas");
        Departamento ventasLatam = new Departamento("Ventas LATAM");
        ventasLatam.agregar(new Empleado("Carla", "Ejecutiva LATAM"));
        ventas.agregar(ventasLatam);
        ventas.agregar(new Empleado("Marco", "Jefe Ventas"));

        // Raíz del organigrama
        Departamento empresa = new Departamento("Empresa XYZ");
        empresa.agregar(ti);
        empresa.agregar(new Empleado("Sofía", "RR.HH."));
        empresa.agregar(ventas);

        // Mostrar todo con una sola llamada en la cima
        empresa.mostrarInfo();
    }
}
