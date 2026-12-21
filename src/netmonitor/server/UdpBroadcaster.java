/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author v
 */
public class UdpBroadcaster {

    private final DatagramSocket socket;
    private final ClientRegistry registry;

    public UdpBroadcaster(ClientRegistry registry) throws SocketException {
        this.socket = new DatagramSocket(6000);
        this.registry = registry;
    }

    public synchronized void enviar(String mensaje) throws IOException {
        if (socket.isClosed()) {
            return;
        }
        byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);

        for (ClientInfo c : registry.obtenirCopiaClients()) {
            try {
                DatagramPacket paquete = new DatagramPacket(datos, datos.length, c.getIp(), c.getUdpPort());
                socket.send(paquete);
            } catch (IOException e) {
                System.err.println("No se ha podido enviar a " + c.getIp() + ": " + e.getMessage());
            }
        }

    }

    public void cerrar() {
        socket.close();
    }
}
