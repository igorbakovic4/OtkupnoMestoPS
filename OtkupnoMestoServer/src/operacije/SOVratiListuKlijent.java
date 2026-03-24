package operacije;

import domen.Klijent;
import domen.OpstaDomenskaKlasa;
import java.util.List;

/**
 *
 * @author igor
 */
public class SOVratiListuKlijent extends OpstaSO {

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        List<OpstaDomenskaKlasa> klijenti = bbp.pronadjiSlogove(odk, odk.vratiUslovZaNadjiSlogove());
        if(klijenti != null) {
            rezultat = klijenti;
            bbp.postaviPorukuMetode("Sistem je našao klijente po zadatim kriterijumima.");
            return true;
        }
        
        bbp.postaviPorukuMetode("Sistem ne može da nadje klijente po zadatim kriterijumima.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
