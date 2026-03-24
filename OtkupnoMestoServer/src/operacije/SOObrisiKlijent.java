package operacije;

import domen.EvidencijaOtkupa;
import domen.Klijent;
import domen.OpstaDomenskaKlasa;

/**
 *
 * @author igor
 */
public class SOObrisiKlijent extends OpstaSO {

    public SOObrisiKlijent() {
        transakcija = true;
    }

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        if(!bbp.obrisiSlog(odk)) {
            bbp.postaviPorukuMetode("Sistem ne može da obriše klijenta.");
            return false;
        }
        
        bbp.postaviPorukuMetode("Sistem je obrisao klijenta.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        Klijent k = (Klijent) odk;
        EvidencijaOtkupa kriterijum = new EvidencijaOtkupa();
        kriterijum.setKlijent(k);

        OpstaDomenskaKlasa evidencija = bbp.pronadjiSlog(kriterijum, "EvidencijaOtkupa.idKlijent = " + k.getIdKlijent());

        if(evidencija != null) {
            bbp.postaviPorukuMetode("Ne može se obrisati klijent koji ima evidentiran otkup.");
            return false;
        }
        return true;
    }
    
}
