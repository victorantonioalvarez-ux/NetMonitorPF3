/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netmonitor.client;


import java.net.DatagramSocket;

/**
 *
 * @author v
 */
public class UdpNotificationListener{
    private final DatagramSocket socketUdp;
    
    public UdpNotificationListener(DatagramSocket socketUdp) {
        this.socketUdp = socketUdp;
    }
}
