/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.client;


import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

/**
 *
 * @author v
 */
public class UdpNotificationListener implements Runnable{
    private final DatagramSocket socketUdp;
    
    public UdpNotificationListener(DatagramSocket socketUdp) {
        this.socketUdp = socketUdp;
    }
    
    @Override
    public void run(){
        byte[] buffer = new byte[1024];
        while (!socketUdp.isClosed()) {
            try {
                DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
                socketUdp.receive(paquete);
                String texto = new String(paquete.getData(), 0, paquete.getLength());
                System.out.println("\n[ALERTA UDP] " + texto);
            } catch (SocketException e) {
                break;
            } catch (IOException e) {
                System.err.println("Error al recibir la notificación: " + e.getMessage());
            }
        }
    }
}
