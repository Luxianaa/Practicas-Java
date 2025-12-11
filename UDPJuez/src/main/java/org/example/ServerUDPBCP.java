package org.example;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ServerUDPBCP {
    // Puerto UDP del banco BCP (ajusta si ya tienes definido uno)
    private static final int PORT = 5002;

    // "Base de datos" mínima: CI -> lista "cuenta-saldo"
    private static final Map<String, List<String>> cuentasPorCI = new HashMap<>();

    static {
        // Ejemplo del enunciado
        cuentasPorCI.put("11021654", Arrays.asList("657654-6000"));
        // Otros ejemplos opcionales (puedes quitar si no los necesitas)
        cuentasPorCI.put("99999999", Arrays.asList("1001-1500", "1002-250"));
        // Si un CI no está en el mapa => respuesta vacía (sin cuentas)
    }

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Servidor UDP BCP escuchando en puerto " + PORT + " ...");

            byte[] buffer = new byte[1024];

            while (true) {
                // 1) Recibir solicitud
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                String mensaje = new String(
                        request.getData(), 0, request.getLength(), StandardCharsets.UTF_8
                ).trim();

                // 2) Parsear "Buscar:ci"
                String respuesta = procesarConsulta(mensaje);

                // 3) Enviar respuesta (puede ser "" si no hay cuentas o formato inválido)
                byte[] out = respuesta.getBytes(StandardCharsets.UTF_8);
                InetAddress clienteAddr = request.getAddress();
                int clientePort = request.getPort();

                DatagramPacket reply = new DatagramPacket(out, out.length, clienteAddr, clientePort);
                socket.send(reply);
            }

        } catch (IOException e) {
            System.err.println("Error en servidor BCP: " + e.getMessage());
        }
    }

    private static String procesarConsulta(String mensaje) {
        // Formato esperado exacto: "Buscar:<ci>"
        if (mensaje == null || !mensaje.startsWith("Buscar:")) {
            // Si no cumple el protocolo, devolver cadena vacía
            return "";
        }

        String ci = mensaje.substring("Buscar:".length()).trim();
        if (ci.isEmpty()) {
            return "";
        }

        // Buscar cuentas del CI en BCP
        List<String> cuentas = cuentasPorCI.get(ci);

        if (cuentas == null || cuentas.isEmpty()) {
            // Sin cuentas -> cadena vacía (tal como pide el enunciado)
            return "";
        }

        // Unir en el formato "cuenta1-saldo1:cuenta2-saldo2:..."
        return String.join(":", cuentas);
    }
}
