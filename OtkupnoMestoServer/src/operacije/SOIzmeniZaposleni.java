package operacije;

import domen.OpstaDomenskaKlasa;
import domen.Zaposleni;

/**
 *
 * @author igor
 */
public class SOIzmeniZaposleni extends OpstaSO {

    public SOIzmeniZaposleni() {
        transakcija = true;
    }

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        if(!bbp.izmeniSlog(odk)) {
            bbp.postaviPorukuMetode("Sistem ne može da izmeni zapolsenog.");
            return false;
        }
        
        bbp.postaviPorukuMetode("Sistem je izmenio zapolsenog.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        Zaposleni z = (Zaposleni) odk;
        if(z.getIdZaposleni() <= 0) {
            bbp.postaviPorukuMetode("Zaposleni nije validan.");
            return false;
        }
 
        String uslov = "korisnickoIme = '" + z.getKorisnickoIme() + "' AND idZaposleni != " + z.getIdZaposleni();
        OpstaDomenskaKlasa postojeci = bbp.pronadjiSlog(new Zaposleni(), uslov);
        if(postojeci != null) {
            bbp.postaviPorukuMetode("Korisničko ime je zauzeto.");
            return false;
        }
        return true;
    }
    
}
