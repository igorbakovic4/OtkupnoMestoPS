package operacije;

import domen.OpstaDomenskaKlasa;
import java.util.List;

/**
 *
 * @author igor
 */
public class SOVratiListuSviZaposleni extends OpstaSO {

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        List<OpstaDomenskaKlasa> zaposleni = bbp.pronadjiSlogove(odk, odk.vratiUslovZaNadjiSlogove());
        if(zaposleni != null) {
            rezultat = zaposleni;
            bbp.postaviPorukuMetode("Sistem je našao zaposlene po zadatim kriterijumima.");
            return true;
        }
        
        bbp.postaviPorukuMetode("Sistem ne može da nadje zaposlene po zadatim kriterijumima.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
