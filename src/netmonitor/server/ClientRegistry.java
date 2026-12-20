/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.server;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author v
 */
public class ClientRegistry {

    private final List<ClientInfo> clients = new ArrayList<>();

    public synchronized void registrarClient(ClientInfo info) {
        clients.add(info);
    }

    public synchronized void eliminarClient(ClientInfo info) {
        clients.remove(info);
    }

    public synchronized int getTotalClients() {
        return clients.size();
    }

    public synchronized List<ClientInfo> obtenirCopiaClients() {
        List<ClientInfo> copiaClients = new ArrayList<>();
        for (ClientInfo list : clients) {
            copiaClients.add(list);
        }
        return copiaClients;
    }
}
