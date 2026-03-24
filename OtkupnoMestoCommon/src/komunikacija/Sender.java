package komunikacija;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author igor
 */
public class Sender {
    
    private Socket socket;
    private ObjectOutputStream out;

    public Sender(Socket socket) {
        this.socket = socket;
        open();
    }
    
    public void send(Object object) {
    
        try {
            
            out.writeObject(object);
            out.flush();
        
        } catch(IOException ex) {
            System.out.println("Greska pri slanju: " + ex.getMessage());
            ex.printStackTrace();
            close();
        }
    
    }

    private void open() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
        } catch (IOException ex) {
            System.out.println("Greska pri otvaranju output stream-a: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    private void close() {
        try {
            if(out != null) out.close();
        } catch (IOException ex) {
            System.out.println("Greska pri zatvaranju output stream-a: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
}
