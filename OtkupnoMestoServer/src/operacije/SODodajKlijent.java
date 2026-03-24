package operacije;

import domen.Klijent;
import domen.OpstaDomenskaKlasa;
import static operacije.OpstaSO.bbp;

/**
 *
 * @author igor
 */
public class SODodajKlijent extends OpstaSO {

    public SODodajKlijent() {
        transakcija = true;
    }
    
    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) { 
        Klijent klijent = (Klijent) odk;
        int id = bbp.dodajSlog(klijent);
        
        if(id == -1) {
            bbp.postaviPorukuMetode("Sistem ne može da zapamti klijenta.");
            return false;
        }
        
        klijent.setIdKlijent(id);
        rezultat = klijent;
        bbp.postaviPorukuMetode("Sistem je zapamtio klijenta.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        Klijent k = (Klijent) odk;
        if(k.getIme() == null || k.getIme().isEmpty() || k.getPrezime()== null || k.getPrezime().isEmpty()) {
            bbp.postaviPorukuMetode("Ime/prezime klijenta ne sme biti prazno.");
            return false;
        }
        if(k.getMesto() == null) {
            bbp.postaviPorukuMetode("Mesto mora biti izabrano.");
            return false;
        }
        return true;
    }

}
