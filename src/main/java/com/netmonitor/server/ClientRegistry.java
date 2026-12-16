package com.netmonitor.server;

import java.util.ArrayList;
import java.util.List;

public class ClientRegistry {
    private List<ClientInfo> clients = new ArrayList<>();

    public synchronized void registrarClient(ClientInfo info){
        if(!clients.contains(info)){
            clients.add(info);
        }
    }

    public synchronized void eliminarClient(ClientInfo info){
        clients.remove(info);
    }

    public synchronized int getTotalClients(){
        return clients.size();
    }

    public synchronized List<ClientInfo> obtenirCopiaClients(){
        return new ArrayList<>(clients);
    }
}
