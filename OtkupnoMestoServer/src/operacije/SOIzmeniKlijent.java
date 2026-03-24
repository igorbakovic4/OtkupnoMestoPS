package operacije;

import domen.OpstaDomenskaKlasa;

/**
 *
 * @author igor
 */
public class SOIzmeniKlijent extends OpstaSO {

    public SOIzmeniKlijent() {
        transakcija = true;
    }

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        if(!bbp.izmeniSlog(odk)) {
            bbp.postaviPorukuMetode("Sistem ne može da izmeni klijenta.");
            return false;
        }
        
        bbp.postaviPorukuMetode("Sistem je izmenio klijenta.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
