package operacije;

import domen.OpstaDomenskaKlasa;
import spp.BrokerBazePodataka;
import spp.BrokerMySQL;

/**
 *
 * @author igor
 */
public abstract class OpstaSO {
    protected static BrokerBazePodataka bbp = BrokerMySQL.getInstance();
    protected boolean transakcija = false;
    protected Object rezultat;
    
    synchronized public static boolean opsteIzvrsenjeSO(OpstaDomenskaKlasa odk, OpstaSO so) { 
        
        try {
            if(!so.preduslovi(odk)) return false;
            
            if (!so.otvoriBazu()) return false;
            
            boolean signal = so.izvrsenjeSO(odk);
            
            if (so.transakcija) {
                if(signal) so.commitTransakcije();
                else so.rollbackTransakcije();
            }
            
            return signal;
            
        } catch (Exception ex) {
            System.out.println("Greška u izvršenju SO: " + ex.getMessage());
            if(so.transakcija) bbp.rollbackTransakcije();
        } finally {
            bbp.zatvoriBazu();
        }
        return false;
    }
    
    protected abstract boolean izvrsenjeSO(OpstaDomenskaKlasa odk);
    protected abstract boolean preduslovi(OpstaDomenskaKlasa odk);
    
    boolean otvoriBazu() { 
        bbp.isprazniPoruku();
        return bbp.otvoriBazu();
    }
    
    boolean commitTransakcije() { return bbp.commitTransakcije();}
    
    boolean rollbackTransakcije() { return bbp.rollbackTransakcije();}
    
    public String vratiPorukuMetode() { return bbp.vratiPorukuMetode(); }
    
    public Object getRezultat() {
        return rezultat;
    }
}
