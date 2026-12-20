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
import java.util.Scanner;

/**
 *
 * @author v
 */
public class TcpClient {

    public static void main(String[] args) {
        Socket socketTcp = null;
        DatagramSocket socketUdp = null;

        try {
            socketTcp = new Socket("127.0.0.1", 5000);
            socketUdp = new DatagramSocket();
            int puertoUdp = socketUdp.getLocalPort();

            PrintWriter salida = new PrintWriter(socketTcp.getOutputStream(), true);
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socketTcp.getInputStream()));

            salida.println("UDPPORT " + puertoUdp);
            new Thread(new UdpNotificationListener(socketUdp)).start();

            Scanner teclado = new Scanner(System.in);
            boolean salir = false;

            while (!salir) {
                mostrarMenu();
                String opcion = teclado.nextLine().trim();
                String comando;

                switch (opcion) {
                    case "1":
                        comando = "TIME";
                        break;
                    case "2":
                        System.out.print("Texto a enviar: ");
                        comando = "ECHO " + teclado.nextLine();
                        break;
                    case "3":
                        comando = "COUNT";
                        break;
                    case "4":
                        comando = "BYE";
                        break;
                    case "5":
                        comando = "SHUTDOWN";
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        continue;
                }
                
                salida.println(comando);
                String respuesta = entrada.readLine();

                if (respuesta == null) {
                    System.out.println("El servidor ha cerrado la conexión.");
                    salir = true;
                } else {
                    System.out.println("Respuesta: " + respuesta);
                    if (comando.equals("BYE")) {
                        salir = true;
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }finally{
            if (socketUdp != null) {
                socketUdp.close();
            }
            if (socketTcp != null) {
                try {
                    socketTcp.close();
                } catch (IOException e) {
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n--- NetMonitor ---");
        System.out.println("1. TIME");
        System.out.println("2. ECHO");
        System.out.println("3. COUNT");
        System.out.println("4. BYE");
        System.out.println("5. SHUTDOWN");
        System.out.print("Elige una opción: ");
    }
}