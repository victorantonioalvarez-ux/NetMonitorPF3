/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 *
 * @author Alumne
 */
public class ClientHandler implements Runnable{

    private final Socket socket;
    private final ClientRegistry registro;
    private final UdpBroadcaster emisor;
    private final TcpServer servidor;
    private ClientInfo info = null;

    public ClientHandler(Socket socket, ClientRegistry registro,
            UdpBroadcaster emisor, TcpServer servidor) {
        this.socket = socket;
        this.registro = registro;
        this.emisor = emisor;
        this.servidor = servidor;
    }

    @Override
    public void run() {
        String ip = socket.getInetAddress().getHostAddress();

        try {
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
        }catch (IOException e) {
            System.out.println("Conexión perdida con " + ip + ": " + e.getMessage());
        }
    }
}
