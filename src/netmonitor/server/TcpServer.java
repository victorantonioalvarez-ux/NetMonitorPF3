/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 *
 * @author Alumne
 */
public class TcpServer {

    private static final int PUERTO_TCP = 5000;

    private final ClientRegistry registro = new ClientRegistry();
    private final ExecutorService pool = Executors.newCachedThreadPool();
    private final Set<Socket> conexiones = ConcurrentHashMap.newKeySet();
    private ServerSocket serverSocket;
    private UdpBroadcaster emisor;
    private boolean apagado = false;

    public void iniciar() {
        try {
            emisor = new UdpBroadcaster(registro);
            serverSocket = new ServerSocket(PUERTO_TCP);
            System.out.println("Servidor escuchando en el puerto " + PUERTO_TCP);

            while (!serverSocket.isClosed()) {
                try {
                    Socket socket = serverSocket.accept();
                    conexiones.add(socket);
                    pool.execute(new ClientHandler(socket, registro, emisor, this));
                } catch (SocketException e) {
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }finally {
            apagar();
        }
    }

    public void quitarConexion(Socket socket) {
        conexiones.remove(socket);
    }
    
     public synchronized void apagar() {
        if (apagado) {
            return;
        }
        apagado = true;
        System.out.println("Apagando el servidor...");

        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            // Ya esta cerrado
        }

        for (Socket s : conexiones) {
            try {
                s.close();
            } catch (IOException e) {
                // Ya esta cerrado
            }
        }
        if (emisor != null) {
            emisor.cerrar();
        }
        pool.shutdown();
    }

    public static void main(String[] args) {
        new TcpServer().iniciar();
    }
}
