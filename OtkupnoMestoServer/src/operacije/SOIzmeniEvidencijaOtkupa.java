package operacije;

import domen.EvidencijaOtkupa;
import domen.OpstaDomenskaKlasa;
import domen.StavkaEvidencije;

/**
 *
 * @author igor
 */
public class SOIzmeniEvidencijaOtkupa extends OpstaSO {

    public SOIzmeniEvidencijaOtkupa() {
        transakcija = true;
    }

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        EvidencijaOtkupa eo = (EvidencijaOtkupa) odk;
    
        if(!bbp.izmeniSlog(eo)) {
            bbp.postaviPorukuMetode("Sistem ne može da izmeni evidenciju otkupa.");
            return false;
        }

        //brisu se stare
        StavkaEvidencije kriterijum = new StavkaEvidencije();
        kriterijum.setIdEvidencijaOtkupa(eo.getIdEvidencijaOtkupa());
        if(!bbp.obrisiSlog(kriterijum)) {
            bbp.postaviPorukuMetode("Sistem ne može da izmeni evidenciju otkupa.");
            return false;
        }

        //upisuju se nove
        int rb = 1;
        for(StavkaEvidencije stavka : eo.getStavkeEvidencije()) {
            stavka.setIdEvidencijaOtkupa(eo.getIdEvidencijaOtkupa());
            stavka.setRb(rb++);
            if(bbp.dodajSlog(stavka) == -1) {
                bbp.postaviPorukuMetode("Sistem ne može da izmeni evidenciju otkupa.");
                return false;
            }
        }
        
        bbp.postaviPorukuMetode("Sistem je izmenio evidenciju otkupa.");
        rezultat = eo;
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
