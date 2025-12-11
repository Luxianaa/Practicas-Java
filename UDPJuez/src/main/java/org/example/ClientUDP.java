/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.example;

/**
 *
 * @author Carlos
 */
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientUDP {

    // Los argumentos proporcionan el mensaje y el nombre del servidor
    public static void main(String args[]) {
        // Puerto del servidor BCP (debe coincidir con el del servidor)
        int puerto = 5002;
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Introduzca CI: ");
            String ci = sc.next().trim();

            String ip = "localhost"; // Cambia si el servidor no está en local
            DatagramSocket socketUDP = new DatagramSocket();

            // Mensaje exacto del protocolo: "Buscar:<ci>"
            String comando = "Buscar:" + ci;
            byte[] mensaje = comando.getBytes(StandardCharsets.UTF_8);

            InetAddress hostServidor = InetAddress.getByName(ip);

            // Construimos un datagrama para enviar el mensaje al servidor
            DatagramPacket peticion =
                    new DatagramPacket(mensaje, mensaje.length, hostServidor, puerto);

            // Enviamos el datagrama
            socketUDP.send(peticion);

            // Construimos el DatagramPacket que contendrá la respuesta
            byte[] bufer = new byte[1024];
            DatagramPacket respuesta = new DatagramPacket(bufer, bufer.length);
            socketUDP.receive(respuesta);

            // Decodificar usando el largo real del paquete y UTF-8
            String textoRespuesta = new String(
                    respuesta.getData(), 0, respuesta.getLength(), StandardCharsets.UTF_8
            ).trim();

            // Imprimir tal cual devuelve el servidor:
            // - "cuenta-saldo:..." o "" (cadena vacía si no hay cuentas)
            System.out.println("Respuesta: " + textoRespuesta);

            // Cerramos el socket
            socketUDP.close();

        } catch (SocketException e) {
            System.out.println("Socket: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO: " + e.getMessage());
        }
    }
}
