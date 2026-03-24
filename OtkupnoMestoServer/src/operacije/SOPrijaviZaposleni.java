package operacije;

import domen.OpstaDomenskaKlasa;
import domen.Zaposleni;

/**
 *
 * @author igor
 */
public class SOPrijaviZaposleni extends OpstaSO {

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        Zaposleni korisnik = (Zaposleni) odk;
        String uslov = "WHERE korisnickoIme = '" + korisnik.getKorisnickoIme() + "' AND sifra = '" + korisnik.getLozinka() + "'";
        korisnik = (Zaposleni) bbp.pronadjiSlog(odk,uslov);
        
        if(korisnik != null) {
            rezultat = korisnik;
            bbp.postaviPorukuMetode("Korisničko ime i šifra su ispravni.");
            return true;
        }
        bbp.postaviPorukuMetode("Korisničko ime i šifra nisu ispravni.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
