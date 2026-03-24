package threads;

import domen.*;
import forma.kontroler.KontrolerForme;
import komunikacija.*;
import java.io.IOException;
import java.net.Socket;
import operacije.kontroler.KontrolerSO;

/**
 *
 * @author igor
 */
public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final Sender sender;
    private final Receiver receiver;
    private final KontrolerForme kontrolerForme;
    private Zaposleni prijavljeniKorisnik;
    private boolean radi;

    public ClientHandler(Socket clientSocket1, KontrolerForme kontrolerForme1) {
        clientSocket = clientSocket1;
        kontrolerForme = kontrolerForme1;
        sender = new Sender(clientSocket);
        receiver = new Receiver(clientSocket);
        radi = true;
        
    }
    
    @Override
    public void run() {
        
        while (radi) {
            
            try {
                Zahtev zahtev = (Zahtev) receiver.receive();
                if(zahtev == null) {
                    stopThread();
                    break;
                }
                
                if(zahtev.getOperacija().name().equals("ODJAVA")) {
                    odjaviKorisnika();
                    break;
                }
                
                Odgovor odgovor = new Odgovor();
                
                try {
                    String kljuc = zahtev.getOperacija().name()
                            + "_" + ((OpstaDomenskaKlasa)zahtev.getPodatak()).vratiImeKlase();
                    
                    Object rezultat = KontrolerSO.getInstance().izvrsi(kljuc, (OpstaDomenskaKlasa) zahtev.getPodatak());
                    odgovor.setRezultat(rezultat);
                    
                    if(kljuc.equals("PRIJAVA_Zaposleni")) {
                        prijavljeniKorisnik = (Zaposleni) odgovor.getRezultat();
                        if(!kontrolerForme.ulogovan(prijavljeniKorisnik))
                            kontrolerForme.ubaciKorisnika(prijavljeniKorisnik);
                        else
                            odgovor.setGreska("Korisnik je već ulogovan.");
                    }
                } catch(Exception ex) {
                    odgovor.setGreska(ex.getMessage());
                }
                
                sender.send(odgovor);
                
            } catch (Exception ex) {
                break;
            }
        } 
        
        odjaviKorisnika();
    }
    
    private void odjaviKorisnika() {
        if(prijavljeniKorisnik != null) kontrolerForme.izbaciKorisnika(prijavljeniKorisnik);
        stopThread();
    }
    
    public void stopThread() {
        radi = false;
        try {
            clientSocket.close();
        } catch(IOException ex){
            System.out.println("Greska pri zaustavljanju niti: " + ex.getMessage());
        }
    }

    

}