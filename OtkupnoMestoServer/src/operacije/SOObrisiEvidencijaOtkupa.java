package operacije;

import domen.EvidencijaOtkupa;
import domen.OpstaDomenskaKlasa;
import domen.StavkaEvidencije;

/**
 *
 * @author igor
 */
public class SOObrisiEvidencijaOtkupa extends OpstaSO {

    public SOObrisiEvidencijaOtkupa() {
        transakcija = true;
    }

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        EvidencijaOtkupa eo = (EvidencijaOtkupa) odk;
        
        //stavke
        StavkaEvidencije kriterijum = new StavkaEvidencije();
        kriterijum.setIdEvidencijaOtkupa(eo.getIdEvidencijaOtkupa());
        if(!bbp.obrisiSlog(kriterijum)) {
            bbp.postaviPorukuMetode("Sistem ne može da obriše evidenciju otkupa.");
            return false;
        }
        
        //sama evidencija
        if(!bbp.obrisiSlog(eo)) {
            bbp.postaviPorukuMetode("Sistem ne može da obriše evidenciju otkupa.");
            return false;
        }
        
        bbp.postaviPorukuMetode("Sistem je obrisao evidenciju otkupa.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        EvidencijaOtkupa eo = (EvidencijaOtkupa) odk;
        if(eo.getIdEvidencijaOtkupa() <= 0) {
            bbp.postaviPorukuMetode("Evidencija nije validna.");
            return false;
        }
        return true;
    }
    
}
