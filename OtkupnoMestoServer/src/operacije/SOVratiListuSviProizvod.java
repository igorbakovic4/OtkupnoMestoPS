package operacije;

import domen.OpstaDomenskaKlasa;
import java.util.List;

/**
 *
 * @author igor
 */
public class SOVratiListuSviProizvod extends OpstaSO {

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        List<OpstaDomenskaKlasa> proizvodi = bbp.pronadjiSlogove(odk, odk.vratiUslovZaNadjiSlogove());
        
        if(proizvodi != null) {
            rezultat = proizvodi;
            bbp.postaviPorukuMetode("Sistem je našao proizvode po zadatim kriterijumima.");
            return true;
        }
        
        bbp.postaviPorukuMetode("Sistem ne može da nadje proizvode po zadatim kriterijumima.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
