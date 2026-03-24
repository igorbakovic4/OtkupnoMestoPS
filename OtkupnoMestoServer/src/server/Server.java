package server;

import forma.kontroler.KontrolerForme;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import konfiguracija.Konfiguracija;
import threads.ClientHandler;

/**
 *
 * @author igor
 */
public class Server implements Runnable {
    
    private ServerSocket serverSocket;
    private boolean radi;
    private final List<ClientHandler> clients;
    private final KontrolerForme kontrolerForme;

    public Server(KontrolerForme kontrolerForme) {
        this.kontrolerForme = kontrolerForme;
        clients = Collections.synchronizedList(new ArrayList<>());
        radi = true;
    }
    
    @Override
    public void run() {
        
        try {
            int port = Konfiguracija.getInstance().getServerPort();
            serverSocket = new ServerSocket(port);
            System.out.println("Server je pokrenut na portu " + port + "...");
            while(radi) {
            
                Socket clientSocket = serverSocket.accept();
                System.out.println("Klijent je uspesno povezan");
                
                ClientHandler clientHandler = new ClientHandler(clientSocket, kontrolerForme);
                clients.add(clientHandler);
                new Thread(clientHandler).start();
            
            }
        
        } catch(IOException ex) {
            if(radi) {
                System.out.println("Greska na serveru: " + ex.getMessage());
                ex.printStackTrace();
            }
        } finally {
            stopServer();
        }
        
    }

    public void stopServer() {
        if(!radi) return;
        
        radi = false;
        try {
            if(serverSocket != null && !serverSocket.isClosed())
                serverSocket.close();
            
            synchronized(clients) {
                for(ClientHandler ch : clients) {
                    ch.stopThread();
                }
                clients.clear();
            }
            
            System.out.println("Server je zaustavljen.");
        } catch (IOException ex) {
            System.out.println("Greska prilikom zaustavljanja servera: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    public boolean isAlive() {
        return serverSocket != null && !serverSocket.isClosed();
    }

    public List<ClientHandler> getClients() {
        return clients;
    }
    
    
    
}
