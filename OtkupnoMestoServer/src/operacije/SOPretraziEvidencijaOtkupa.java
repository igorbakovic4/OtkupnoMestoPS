package operacije;

import domen.EvidencijaOtkupa;
import domen.OpstaDomenskaKlasa;
import domen.StavkaEvidencije;
import java.util.List;

/**
 *
 * @author igor
 */
public class SOPretraziEvidencijaOtkupa extends OpstaSO {

    private EvidencijaOtkupa evidencija;
    
    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        String uslov = "JOIN Klijent ON Klijent.idKlijent = EvidencijaOtkupa.idKlijent " +
           "JOIN Zaposleni ON Zaposleni.idZaposleni = EvidencijaOtkupa.idZaposleni " +
           "WHERE EvidencijaOtkupa.idEvidencijaOtkupa = " + ((EvidencijaOtkupa) odk).getIdEvidencijaOtkupa();
        
        
        evidencija = (EvidencijaOtkupa) bbp.pronadjiSlog(odk, uslov);
        if(evidencija == null) {
            bbp.postaviPorukuMetode("Sistem ne može da nadje evidenciju otkupa.");
            return false;
        }
        
        uslov = "JOIN Proizvod ON StavkaEvidencije.idProizvod = Proizvod.idProizvod " +
           "WHERE idEvidencijaOtkupa = " + ((EvidencijaOtkupa) odk).getIdEvidencijaOtkupa();
        StavkaEvidencije stavka = new StavkaEvidencije();
        stavka.setIdEvidencijaOtkupa(evidencija.getIdEvidencijaOtkupa());
        
        List<StavkaEvidencije> stavke = (List<StavkaEvidencije>)(List<?>) bbp.pronadjiSlogove(stavka, uslov);
        if(stavke != null) {
            evidencija.setStavkeEvidencije(stavke);
            rezultat = evidencija;
            bbp.postaviPorukuMetode("Sistem je našao evidenciju otkupa.");
            return true;
        }
        bbp.postaviPorukuMetode("Sistem ne može da nadje evidenciju otkupa.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        EvidencijaOtkupa eo = (EvidencijaOtkupa) odk;  // ✅
        if(eo.getIdEvidencijaOtkupa() <= 0) {
            bbp.postaviPorukuMetode("Evidencija nije validna.");
            return false;
        }
        return true;
    }
    
}
