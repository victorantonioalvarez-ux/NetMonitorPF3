/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.server;

import java.net.InetAddress;

/**
 *
 * @author v
 */
public class ClientInfo {

     private final InetAddress ip;
     private final int udpPort;

    public ClientInfo(InetAddress ip, int udpPort) {
        this.ip = ip;
        this.udpPort = udpPort;
    }

    public InetAddress getIp() {
        return ip;
    }

    public int getUdpPort() {
        return udpPort;
    }


}
