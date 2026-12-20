/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.Socket;

/**
 *
 * @author v
 */
public class TcpClient {
    public static void main(String[] args){
        Socket socketTcp = null;
        DatagramSocket socketUdp = null;
        
        try{
            socketTcp = new Socket("129.0.0.1", 5000);
            socketUdp = new DatagramSocket();
            int puertoUdp = socketUdp.getLocalPort();
            
            PrintWriter salida = new PrintWriter(socketTcp.getOutputStream(), true);
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socketTcp.getInputStream()));
            
        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }
}
