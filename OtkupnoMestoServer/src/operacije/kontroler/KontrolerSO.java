package operacije.kontroler;

import domen.OpstaDomenskaKlasa;
import java.util.HashMap;
import java.util.Map;
import operacije.*;

/**
 *
 * @author igor
 */
public class KontrolerSO {
    
    private final Map<String, OpstaSO> operacije = new HashMap<>();
    private static KontrolerSO instance;
    
    private KontrolerSO() {
        registrujOperacije();
    }
    
    public static KontrolerSO getInstance() {
        if(instance == null)
            instance = new KontrolerSO();
        return instance;
    }
    
    public Object izvrsi(String kljuc, OpstaDomenskaKlasa odk) throws Exception {
        OpstaSO so = operacije.get(kljuc);
        
        if(so == null)
            throw new Exception("Nepoznata operacija: " + kljuc);
        
        boolean signal = OpstaSO.opsteIzvrsenjeSO(odk, so);
        
        if(!signal)
            throw new Exception(so.vratiPorukuMetode());
        
        return so.getRezultat();
        
    }
    
    private void registrujOperacije() {
        operacije.put("PRIJAVA_Zaposleni",            new SOPrijaviZaposleni());
        
        operacije.put("DODAJ_Klijent",                new SODodajKlijent());
        operacije.put("DODAJ_EvidencijaOtkupa",       new SODodajEvidencijaOtkupa());

        operacije.put("IZMENI_Klijent",               new SOIzmeniKlijent());
        operacije.put("IZMENI_EvidencijaOtkupa",      new SOIzmeniEvidencijaOtkupa());
        operacije.put("IZMENI_Zaposleni",             new SOIzmeniZaposleni());

        operacije.put("OBRISI_Klijent",               new SOObrisiKlijent());
        operacije.put("OBRISI_EvidencijaOtkupa",      new SOObrisiEvidencijaOtkupa());

        operacije.put("PRETRAZI_EvidencijaOtkupa",    new SOPretraziEvidencijaOtkupa());
        operacije.put("PRETRAZI_Klijent",             new SOPretraziKlijent());
        
        operacije.put("VRATI_LISTU_Klijent",          new SOVratiListuKlijent());
        operacije.put("VRATI_LISTU_EvidencijaOtkupa", new SOVratiListuEvidencijaOtkupa());
        operacije.put("VRATI_LISTU_Zaposleni",        new SOVratiListuSviZaposleni());
        operacije.put("VRATI_LISTU_Proizvod",         new SOVratiListuSviProizvod());
        operacije.put("VRATI_LISTU_Mesto",            new SOVratiListuSviMesto());
    }
    
}
