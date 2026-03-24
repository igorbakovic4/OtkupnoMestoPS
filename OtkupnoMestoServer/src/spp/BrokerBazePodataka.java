package spp;

import domen.OpstaDomenskaKlasa;
import java.util.List;

/**
 *
 * @author igor
 */
public interface BrokerBazePodataka {
    boolean otvoriBazu();
    boolean zatvoriBazu();
    boolean commitTransakcije();
    boolean rollbackTransakcije();
    
    String vratiPorukuMetode();
    void isprazniPoruku();
    void postaviPorukuMetode(String poruka);
    
    int dodajSlog(OpstaDomenskaKlasa odk);
    boolean izmeniSlog(OpstaDomenskaKlasa odk);
    boolean obrisiSlog(OpstaDomenskaKlasa odk);
    OpstaDomenskaKlasa pronadjiSlog(OpstaDomenskaKlasa odk, String uslov);
    List<OpstaDomenskaKlasa> pronadjiSlogove(OpstaDomenskaKlasa odk, String uslov);
}
