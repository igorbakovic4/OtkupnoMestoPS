package operacije;

import domen.Klijent;
import domen.OpstaDomenskaKlasa;

/**
 *
 * @author igor
 */
public class SOPretraziKlijent extends OpstaSO {

     @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        String uslov = "JOIN Mesto ON Klijent.idMesto = Mesto.idMesto " +
                   "WHERE Klijent.idKlijent = " + ((Klijent) odk).getIdKlijent();
        
        Klijent klijent = (Klijent) bbp.pronadjiSlog(odk, uslov);
        if (klijent == null) {
            bbp.postaviPorukuMetode("Sistem ne može da nadje klijenta.");
            return false;
        }
        rezultat = klijent;
        bbp.postaviPorukuMetode("Sistem je našao klijenta.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        Klijent k = (Klijent) odk;
        if (k.getIdKlijent() <= 0) {
            bbp.postaviPorukuMetode("Klijent nije validan.");
            return false;
        }
        return true;
    }
    
}
