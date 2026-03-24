package komunikacija;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;

/**
 *
 * @author igor
 */
public class Receiver {
    
    private Socket socket;
    private ObjectInputStream in;

    public Receiver(Socket socket) {
        this.socket = socket;
        open();
    }
    
    public Object receive() {
    
        try {
            
            return in.readObject();
            
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Greska pri primanju: " + ex.getMessage());
            ex.printStackTrace();
            close();
        }
        return null;
    }

    private void open() {
        
        try {
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException ex) {
            System.out.println("Greska pri otvaranju input stream-a: " + ex.getMessage());
            ex.printStackTrace();
        }
        
    }
    
    private void close() {
        
        try {
            if(in != null) in.close();
        } catch (IOException ex) {
            System.out.println("Greska pri zatvaranju input stream-a: " + ex.getMessage());
            ex.printStackTrace();
        }
        
    }
    
}
