package komunikacija;

import domen.EvidencijaOtkupa;
import domen.Klijent;
import domen.Mesto;
import domen.OpstaDomenskaKlasa;
import domen.Proizvod;
import domen.StavkaEvidencije;
import domen.Zaposleni;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/**
 *
 * @author igor
 */
public class Komunikacija {
    
    private static Komunikacija instance;
    private Socket socket;
    private Sender sender;
    private Receiver receiver;
    
    private Komunikacija() {
        try {
            socket = new Socket("localhost",9000);
            sender = new Sender(socket);
            receiver = new Receiver(socket);
        } catch (IOException ex) {
            System.out.println("Greska pri povezivanju sa serverom: " + ex.getMessage());
        }
    }
    
    public static Komunikacija getInstance() {
        if(instance == null)
            instance = new Komunikacija();
        return instance;
    }
    
    private Object posalji(OpstaDomenskaKlasa podatak, Operacija operacija) throws Exception {
        Zahtev zahtev = new Zahtev(podatak, operacija);
        if(sender == null) {
            prekiniVezu();
            throw new Exception("Server nije pokrenut.");
        }
        sender.send(zahtev);
        Odgovor odgovor = (Odgovor) receiver.receive();
        if(odgovor == null) {
            prekiniVezu();
            throw new Exception("Veza sa serverom je prekinuta. Probajte ponovo kasnije.");
        }
        if(!odgovor.uspesan())
            throw new Exception(odgovor.getGreska());
        return odgovor.getRezultat();
    }
    
    public void prekiniVezu() {
        try {
            if(socket != null && !socket.isClosed())
                socket.close();
            socket = null;
            sender = null;
            receiver = null;
            instance = null;
        } catch (IOException ex) {
            System.out.println("Greska pri prekidanju veze sa serverom: " + ex.getMessage());
        }
    }
    
    public Zaposleni prijava(Zaposleni zaposleni) throws Exception {
        return (Zaposleni) posalji(zaposleni, Operacija.PRIJAVA);
        
    }
    
    public void odjava(Zaposleni zaposleni) throws Exception {
        try {
            posalji(zaposleni, Operacija.ODJAVA);
        } catch (Exception ex) {
            System.out.println("Greška pri odjavi: " + ex.getMessage());
        } finally {
            prekiniVezu();
        }
        
    }
    
    public Klijent dodajKlijenta(Klijent klijent) throws Exception {
        return (Klijent) posalji(klijent, Operacija.DODAJ);
    }
    
    public List<Mesto> vratiSvaMesta() throws Exception {
        return (List<Mesto>) posalji(new Mesto(), Operacija.VRATI_LISTU);
    }
    
    public List<Klijent> vratiKlijente(Klijent kriterijum) throws Exception {
        return (List<Klijent>) posalji(kriterijum, Operacija.VRATI_LISTU);
    }
    
    public List<EvidencijaOtkupa> vratiEvidencije(EvidencijaOtkupa kriterijum) throws Exception {
        return (List<EvidencijaOtkupa>) posalji(kriterijum, Operacija.VRATI_LISTU);
    }

    public List<Zaposleni> vratiZaposlene() throws Exception {
        return (List<Zaposleni>) posalji(new Zaposleni(), Operacija.VRATI_LISTU);
    }
    
    public List<Proizvod> vratiProizvode() throws Exception {
        return (List<Proizvod>) posalji(new Proizvod(), Operacija.VRATI_LISTU);
    }

    public void obrisiKlijenta(Klijent klijent) throws Exception {
        posalji(klijent, Operacija.OBRISI);
    }

    public void izmeniKlijenta(Klijent klijent) throws Exception {
        posalji(klijent, Operacija.IZMENI);
    }

    public void izmeniZaposlenog(Zaposleni korisnik) throws Exception {
        posalji(korisnik, Operacija.IZMENI);
    }
    
    public void dodajEvidenciju(EvidencijaOtkupa evidencija) throws Exception {
        posalji(evidencija, Operacija.DODAJ);
    }

    public void izmeniEvidenciju(EvidencijaOtkupa evidencija) throws Exception {
        posalji(evidencija, Operacija.IZMENI);
    }

    public List<StavkaEvidencije> vratiStavke(StavkaEvidencije stavka) throws Exception {
        return (List<StavkaEvidencije>) posalji(stavka, Operacija.VRATI_LISTU);
    }

    public void obrisiEvidenciju(EvidencijaOtkupa evidencija) throws Exception {
        posalji(evidencija, Operacija.OBRISI);
    }

    public EvidencijaOtkupa pretraziEvidenciju(EvidencijaOtkupa eo) throws Exception {
        return (EvidencijaOtkupa) posalji(eo, Operacija.PRETRAZI);
    }
    
    public Klijent pretraziKlijenta(Klijent klijent) throws Exception {
       return (Klijent) posalji(klijent, Operacija.PRETRAZI);
}
    
}
