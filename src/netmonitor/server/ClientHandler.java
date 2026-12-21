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
import java.time.LocalTime;

/**
 *
 * @author Alumne
 */
public class ClientHandler implements Runnable {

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

            String primera = entrada.readLine();
            if (primera == null || !primera.startsWith("UDPPORT ")) {
                salida.println("ERROR|Se esperaba UDPPORT <puerto>");
                return;
            }
            int puertoUdp;
            try {
                puertoUdp = Integer.parseInt(primera.substring(8).trim());
            } catch (NumberFormatException e) {
                salida.println("ERROR|Puerto UDP no válido");
                return;
            }

            info = new ClientInfo(socket.getInetAddress(), puertoUdp);
            registro.registrarClient(info);
            emisor.enviar("NEW_CLIENT|" + ip + " se ha conectado");
            emisor.enviar("TOTAL|Actualmente hay " + registro.getTotalClients()
                    + " clientes conectados");

            boolean continuar = true;
            String linea;
            while (continuar && (linea = entrada.readLine()) != null) {
                String[] partes = linea.split(" ", 2);
                String orden = partes[0].toUpperCase();

                switch (orden) {
                    case "TIME":
                        salida.println(LocalTime.now());
                        break;
                    case "ECHO": {
                        String texto = partes.length > 1 ? partes[1] : "";
                        salida.println("OK");
                        emisor.enviar("MSG|" + ip + ": " + texto);
                        break;
                    }
                    case "COUNT":
                        salida.println("CLIENTS|" + registro.getTotalClients());
                        break;
                    case "BYE":
                        salida.println("BYE");
                        continuar = false;
                        break;
                    case "SHUTDOWN":
                        if (socket.getInetAddress().isLoopbackAddress()) {
                            emisor.enviar("SERVER_DOWN|El servidor se apaga");
                            servidor.apagar();
                            continuar = false;
                        } else {
                            salida.println("ERROR|Permiso denegado");
                        }
                        break;
                    default:
                        salida.println("ERROR|Comando desconocido");
                }
            }
        } catch (IOException e) {
            System.out.println("Conexión perdida con " + ip + ": " + e.getMessage());
        } finally {
            if (info != null) {
                registro.eliminarClient(info);
                emisor.enviar("CLIENT_LEFT|" + ip + " se ha desconectado");
                emisor.enviar("TOTAL|Actualmente hay " + registro.getTotalClients()
                        + " clientes conectados");
            }
            servidor.quitarConexion(socket);
            try {
                socket.close();
            } catch (IOException e) {
            }
        }
    }
}
