package com.netmonitor.server;

import java.net.InetAddress;
import java.util.Objects;

public class ClientInfo {
    private final InetAddress address;
    private final int udpPort;

    public ClientInfo(InetAddress address, int udpPort) {
        this.address = address;
        this.udpPort = udpPort;
    }
    
    public InetAddress getAddress() {
        return address;
    }

    public int getUdpPort() {
        return udpPort;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        ClientInfo that = (ClientInfo) obj;
        return udpPort == that.udpPort && address.equals(that.address);
    }

    @Override
    public int hashCode(){
        return Objects.hash(address, udpPort);
    }

}
