package operacije;

import domen.OpstaDomenskaKlasa;
import java.util.List;

/**
 *
 * @author igor
 */
public class SOVratiListuEvidencijaOtkupa extends OpstaSO {

    @Override
    protected boolean izvrsenjeSO(OpstaDomenskaKlasa odk) {
        List<OpstaDomenskaKlasa> evidencije = bbp.pronadjiSlogove(odk, odk.vratiUslovZaNadjiSlogove());
        if(evidencije != null) {
            rezultat = evidencije;
            bbp.postaviPorukuMetode("Sistem je našao evidencije otkupa po zadatim kriterijumima.");
            return true;
        }

        bbp.postaviPorukuMetode("Sistem ne može da nadje evidencije otkupa po zadatim kriterijumima.");
        return false;
    }

    @Override
    protected boolean preduslovi(OpstaDomenskaKlasa odk) {
        return true;
    }
    
}
