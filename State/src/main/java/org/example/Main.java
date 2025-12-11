package org.example;


// ======= Estado (interfaz) =======
interface ConexionState {
    void conectar();
    void desconectar();
    void enviarDatos(String datos);
}

// ======= Contexto =======
class Conexion {
    private ConexionState estado;

    public Conexion() { this.estado = new DesconectadoState(this); }

    void setEstado(ConexionState e) { this.estado = e; }

    public void conectar()          { estado.conectar(); }
    public void desconectar()       { estado.desconectar(); }
    public void enviarDatos(String d){ estado.enviarDatos(d); }

    // Método simple para pasar a Suspendido (no está en la interfaz)
    public void suspender() {
        if (estado instanceof ConectadoState) {
            System.out.println("[Conexion] Suspendiendo...");
            setEstado(new SuspendidoState(this));
            System.out.println("Estado -> Suspendido");
        } else {
            System.out.println("[Conexion] No se puede suspender en este estado.");
        }
    }

    public String estadoNombre() { return estado.getClass().getSimpleName(); }
}

//getClass() obtiene la clase concreta en tiempo de ejecución (p. ej. ConectadoState).
//getSimpleName() devuelve el nombre simple de la clase (sin paquete), ej.: "ConectadoState".

// ======= Estados concretos =======
class DesconectadoState implements ConexionState {
    private final Conexion ctx;
    DesconectadoState(Conexion ctx) { this.ctx = ctx; }

    @Override public void conectar() {
        System.out.println("Conectando...");
        ctx.setEstado(new ConectadoState(ctx));
        System.out.println("Estado -> Conectado");
    }
    @Override public void desconectar() {
        System.out.println("Ya está desconectado.");
    }
    @Override public void enviarDatos(String datos) {
        System.out.println("No se puede enviar. Estado: Desconectado.");
    }
}

class ConectadoState implements ConexionState {
    private final Conexion ctx;
    ConectadoState(Conexion ctx) { this.ctx = ctx; }

    @Override public void conectar() {
        System.out.println("Ya está conectado.");
    }
    @Override public void desconectar() {
        System.out.println("Desconectando...");
        ctx.setEstado(new DesconectadoState(ctx));
        System.out.println("Estado -> Desconectado");
    }
    @Override public void enviarDatos(String datos) {
        System.out.println("Enviando: " + datos + " ✅");
    }
}

class SuspendidoState implements ConexionState {
    private final Conexion ctx;
    SuspendidoState(Conexion ctx) { this.ctx = ctx; }

    @Override public void conectar() {
        System.out.println("Reconectando desde suspendido...");
        ctx.setEstado(new ConectadoState(ctx));
        System.out.println("Estado -> Conectado");
    }
    @Override public void desconectar() {
        System.out.println("Desconectando desde suspendido...");
        ctx.setEstado(new DesconectadoState(ctx));
        System.out.println("Estado -> Desconectado");
    }
    @Override public void enviarDatos(String datos) {
        System.out.println("No se puede enviar. Estado: Suspendido.");
    }
}

// ======= Demo =======
public class Main {
    public static void main(String[] args) {
        Conexion c = new Conexion();
        System.out.println("Estado inicial: " + c.estadoNombre());

        c.enviarDatos("hola");   // no puede (Desconectado)
        c.conectar();            // -> Conectado
        c.enviarDatos("ping");   // OK
        c.suspender();           // -> Suspendido
        c.enviarDatos("pong");   // no puede (Suspendido)
        c.conectar();            // reconecta -> Conectado
        c.enviarDatos("otra vez"); // OK
        c.desconectar();         // -> Desconectado
    }
}
