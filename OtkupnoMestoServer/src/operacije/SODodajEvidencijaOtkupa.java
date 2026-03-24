package operacije;

import domen.EvidencijaOtkupa;
import domen.OpstaDomenskaKlasa;
import domen.StavkaEvidencije;

/**
 *
 * @author igor
 */
public class SODodajEvidencijaOtkupa extends OpstaSO {

    public SODodajEvidencijaOtkupa() {
        transakcija = true;
    }

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) { 
        EvidencijaOtkupa eo = (EvidencijaOtkupa) odk;

        int id = bbp.dodajSlog(eo);
        if(id == -1) {
            bbp.postaviPorukuMetode("Sistem ne može da zapamti evidenciju otkupa.");
            return false;
        }
        eo.setIdEvidencijaOtkupa(id);

        int rb = 1;
        for(StavkaEvidencije stavka : eo.getStavkeEvidencije()) {
            stavka.setIdEvidencijaOtkupa(eo.getIdEvidencijaOtkupa());
            stavka.setRb(rb++);
            if(bbp.dodajSlog(stavka) == -1) {
                bbp.postaviPorukuMetode("Sistem ne može da zapamti evidenciju otkupa.");
                return false;
            }
        }

        rezultat = eo;
        bbp.postaviPorukuMetode("Sistem je zapamtio evidenciju otkupa.");
        return true;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        EvidencijaOtkupa eo = (EvidencijaOtkupa) odk;
        if(eo.getKlijent() == null) {
            bbp.postaviPorukuMetode("Klijent mora biti izabran.");
            return false;
        }
        if(eo.getZaposleni() == null) {
            bbp.postaviPorukuMetode("Zaposleni mora biti definisan.");
            return false;
        }
        if(eo.getStavkeEvidencije() == null || eo.getStavkeEvidencije().isEmpty()) {
            bbp.postaviPorukuMetode("Evidencija mora imati bar jednu stavku.");
            return false;
        }
        return true;
    }

}
