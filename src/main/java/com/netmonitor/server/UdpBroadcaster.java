package com.netmonitor.server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class UdpBroadcaster {
    private DatagramSocket socket;
    private ClientRegistry clientRegistry;

    public UdpBroadcaster(ClientRegistry clientRegistry) throws SocketException {
        this.socket = new DatagramSocket(6000);
        this.clientRegistry = clientRegistry;
    }

    public void broadcast(String missatge) {
        byte[] dades = missatge.getBytes();
        try {
            for (ClientInfo client : clientRegistry.obtenirCopiaClients()) {
                DatagramPacket paquet = new DatagramPacket(
                        dades, dades.length, client.getAddress(), client.getUdpPort()
                );
                synchronized (socket) {
                    if (!socket.isClosed()) {
                        socket.send(paquet);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void tancar() {
        if (socket != null && !socket.isClosed()) {
            socket.close();
        }
    }
}