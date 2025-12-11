package org.example;

import java.util.*;

// === Estrategia ===
interface IStrategyPago { boolean pagar(double monto); }

// === Estrategias concretas ===
class StrategyTarjeta implements IStrategyPago {
    private  String numero, titular, cvv;
    public StrategyTarjeta(String numero, String titular, String cvv) {
        this.numero = numero; this.titular = titular; this.cvv = cvv;
    }
    @Override public boolean pagar(double monto) {
        System.out.println("Tarjeta de " + titular + " — monto: " + monto);
        if (numero.length() < 12 || cvv.length() != 3) { System.out.println("Tarjeta invalida"); return false; }
        System.out.println("Pago con tarjeta "); return true;
    }
}
class StrategyPayPal implements IStrategyPago {
    private final String email;
    public StrategyPayPal(String email) { this.email = email; }
    @Override public boolean pagar(double monto) {
        System.out.println("PayPal (" + email + ") — monto: " + monto);
        System.out.println("PayPal completado"); return true;
    }
}
class StrategyCrypto implements IStrategyPago {
    private final String wallet;
    public StrategyCrypto(String wallet) { this.wallet = wallet; }
    @Override public boolean pagar(double monto) {
        System.out.println("Cripto [" + wallet + "] — monto: " + monto);
        System.out.println("Con Cripto"); return true;
    }
}


class Item {
    private final String nombre; private final double precio;
    public Item(String nombre, double precio) { this.nombre = nombre; this.precio = precio; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    @Override public String toString() { return String.format("%s (Bs %.2f)", nombre, precio); }
}
class CarritoCompras {
    private final List<Item> items = new ArrayList<>();
    private IStrategyPago strategy;
    public void agregarItem(Item i) { items.add(i); }
    public void setStrategy(IStrategyPago s) { strategy = s; }
    public double total() { return items.stream().mapToDouble(Item::getPrecio).sum(); }
    public void mostrarItems() {
        items.forEach(i -> System.out.println("- " + i));
        System.out.printf("Total: Bs %.2f%n", total());
    }
    public void pagar() {
        if (strategy == null) { System.out.println("Selecciona un metood."); return; }
        if (items.isEmpty())   { System.out.println("Carro vacio."); return; }
        boolean ok = strategy.pagar(total());
        if (ok) { System.out.println("Compra realizasa"); items.clear(); }
        else    { System.out.println("Pago rechazado"); }
    }
}

// === Cliente ===
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarritoCompras carro = new CarritoCompras();
        carro.agregarItem(new Item("Mochila", 300));
        carro.agregarItem(new Item("Lapiz", 50));
        carro.agregarItem(new Item("Celular", 1000));
        carro.mostrarItems();

        System.out.println("\nElige método de pago:");
        System.out.println("1) Tarjeta de Crédito");
        System.out.println("2) PayPal");
        System.out.println("3) Criptomoneda");
        System.out.print("> ");
        String opcion = sc.nextLine().trim();

        switch (opcion) {
            case "1" -> {
                System.out.print("Número tarjeta: "); String num = sc.nextLine();
                System.out.print("Titular: "); String tit = sc.nextLine();
                System.out.print("CVV (3 dígitos): "); String cvv = sc.nextLine();
                carro.setStrategy(new StrategyTarjeta(num, tit, cvv));
            }
            case "2" -> {
                System.out.print("Email PayPal: "); String email = sc.nextLine();
                carro.setStrategy(new StrategyPayPal(email));
            }
            case "3" -> {
                System.out.print("Wallet cripto: "); String wallet = sc.nextLine();
                carro.setStrategy(new StrategyCrypto(wallet));
            }
            default -> System.out.println("Opción inválida. No se seleccionó estrategia.");
        }

        System.out.println();
        carro.pagar();
    }
}
