package operacije;

import domen.Mesto;
import domen.OpstaDomenskaKlasa;
import java.util.List;

/**
 *
 * @author igor
 */
public class SOVratiListuSviMesto extends OpstaSO {

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        List<OpstaDomenskaKlasa> mesta = bbp.pronadjiSlogove(odk, odk.vratiUslovZaNadjiSlogove());
        if(mesta != null) {
            rezultat = mesta;
            bbp.postaviPorukuMetode("Sistem je našao mesta po zadatim kriterijumima.");
            return true;
        }
        
        bbp.postaviPorukuMetode("Sistem ne može da nadje mesta po zadatim kriterijumima.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
