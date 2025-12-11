package org.example;

import java.util.*;

// === Observer ===
interface Observador { void actualizar(int temperatura); }

// === Subject ===
class Clima {
    private int temperatura;
    private final List<Observador> obs = new ArrayList<>();

    public void agregarObservador(Observador o) { obs.add(o); }
    public void quitarObservador(Observador o)  { obs.remove(o); }

    public void setTemperatura(int t) {
        this.temperatura = t;
        notificar();
    }
    private void notificar() {
        for (Observador o : obs) o.actualizar(temperatura);
    }
}

// === Observers concretos ===
class PantallaPrincipal implements Observador {
    @Override public void actualizar(int temperatura) {
        System.out.println("Pantalla: Temp = " + temperatura + "°C");
    }
}
class AplicacionMovil implements Observador {
    @Override public void actualizar(int temperatura) {
        if (temperatura >= 30)      System.out.println("App: 🔥 Alerta calor (" + temperatura + "°C)");
        else if (temperatura <= 5)  System.out.println("App: ❄️ Alerta frío (" + temperatura + "°C)");
        else                        System.out.println("App: Temp actual " + temperatura + "°C");
    }
}

// === Cliente ===
public class Main {
    public static void main(String[] args) {
        Clima clima = new Clima();
        clima.agregarObservador(new PantallaPrincipal());
        clima.agregarObservador(new AplicacionMovil());

        clima.setTemperatura(22);
        clima.setTemperatura(31);
        clima.setTemperatura(3);
    }
}
