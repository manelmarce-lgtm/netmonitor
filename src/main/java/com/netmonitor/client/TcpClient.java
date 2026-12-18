package com.netmonitor.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramSocket;
import java.net.Socket;
import java.util.Scanner;

public class TcpClient {
    public static void main(String[] args) {
        try (
               
                Socket socketTcp = new Socket("127.0.0.1", 5000);
                DatagramSocket socketUdp = new DatagramSocket();
                BufferedReader in = new BufferedReader(new InputStreamReader(socketTcp.getInputStream()));
                PrintWriter out = new PrintWriter(socketTcp.getOutputStream(), true);
                Scanner sc = new Scanner(System.in);

        ) {
           
            new Thread(new UdpNotificationListener(socketUdp)).start();
            out.println("UDPPORT " + socketUdp.getLocalPort());
            boolean sortir = false;

            while (!sortir) {
                System.out.println("\n1. TIME | 2. ECHO | 3. COUNT | 4. BYE | 5. SHUTDOWN");
                System.out.print("Opció: ");
                String opcio = sc.nextLine().trim();

                
                switch (opcio) {
                    case "1" -> out.println("TIME");
                    case "2" -> {
                        System.out.print("Text: ");
                        String text = sc.nextLine();
                        out.println("ECHO " + text);
                    }
                    case "3" ->
                        out.println("COUNT");
                    case "4" -> {
                        out.println("BYE");
                        sortir = true;
                    }
                    case "5" -> {
                        out.println("SHUTDOWN");
                        sortir = true;
                    }
                    default -> {
                        System.out.println("Opció no vàlida.");
                        continue;
                    }
                }

                String resposta = in.readLine();
                if (resposta == null) {
                    System.out.println("El servidor s' ha tancat.");
                    break;
                }
                System.out.println("SERVIDOR " + resposta);
            }
        } catch (IOException e) {
            System.err.println("Error de connexió: " + e.getMessage());
        }
    }
}