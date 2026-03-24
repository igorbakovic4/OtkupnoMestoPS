package koordinator;

import domen.Zaposleni;
import java.util.ArrayDeque;
import java.util.Deque;
import kontroleri.OpstiKontrolerKI;

/**
 *
 * @author igor
 */
public class KoordinatorOM implements Koordinator {

    private static KoordinatorOM instance;
    private Zaposleni korisnik;
    
    private final Deque<OpstiKontrolerKI> kontrolerStek = new ArrayDeque<>();
    
    private KoordinatorOM() {
    }
   
    public static KoordinatorOM getInstance() {
        if(instance == null)
            instance = new KoordinatorOM();
        return instance;
    }
    
    @Override
    public Zaposleni getKorisnik() {
        return korisnik;
    }

    @Override
    public void setKorisnik(Zaposleni z) {
        korisnik = z;
    }
    
    @Override
    public void ukloniKontroler(OpstiKontrolerKI kontroler) {
        kontrolerStek.remove(kontroler);
    }
    
    @Override
    public void aktivirajRoditelja(OpstiKontrolerKI roditelj) {
        roditelj.prikaziFormu();
        roditelj.omoguciFormu();
    }
  
    @Override
    public void otvori(OpstiKontrolerKI kontroler, boolean isDialog) {
        if(!kontrolerStek.isEmpty()) {
            OpstiKontrolerKI trenutni = kontrolerStek.peek();
            
            if(trenutni != null) {
                kontroler.setRoditelj(trenutni);
                if(isDialog) trenutni.onemoguciFormu();
                else trenutni.sakrijFormu();
            }
        }
        
        kontrolerStek.push(kontroler);
        kontroler.otvoriFormu();
    }
    
    /*
    public void otvoriFrmLogin() {
        KKILogin klf = new KKILogin(new FrmLogin());
        kontroleri.put(KKILogin.class, klf);
        klf.otvoriFormu();
        
        if(kontroleri.containsKey(KKIGlavnaForma.class))
            kontroleri.remove(KKIGlavnaForma.class);
    }

    public void otvoriFrmGlavna() {
        //otvaramo glavnu formu
        KKIGlavnaForma kgf = new KKIGlavnaForma(new FrmGlavna());
        kontroleri.put(KKIGlavnaForma.class, kgf);
        kgf.otvoriFormu();
        
        //zatvaramo login formu
        if(kontroleri.containsKey(KKILogin.class))
            kontroleri.remove(KKILogin.class);
    }

    public void otvoriFrmKreirajKlijent() {
        //otvaramo formu za kreiranje klijenta
        KKIKreirajKlijent kkk = new KKIKreirajKlijent(new FrmKreirajKlijent());
        kontroleri.put(KKIKreirajKlijent.class, kkk);
        kkk.otvoriFormu();
        
        //sakrivamo glavnu formu ili onemogucavamo formu za kreiranje evidencije
        if(kontroleri.containsKey(KKIKreirajEvidencijaOtkupa.class))
            kontroleri.get(KKIKreirajEvidencijaOtkupa.class).onemoguciFormu();
        else if(kontroleri.containsKey(KKIGlavnaForma.class))
            kontroleri.get(KKIGlavnaForma.class).sakrijFormu();
    }
    
    public void zatvoriFrmKreirajKlijent() {
        kontroleri.remove(KKIKreirajKlijent.class);
        
        //prikazujemo formu koju ju je pozvala
        if(kontroleri.containsKey(KKIKreirajEvidencijaOtkupa.class))
            kontroleri.get(KKIKreirajEvidencijaOtkupa.class).omoguciFormu();
        else if(kontroleri.containsKey(KKIGlavnaForma.class))
            kontroleri.get(KKIGlavnaForma.class).prikaziFormu();
        
    }
    
    public void otvoriFrmKreirajEvidencijaOtkupa() {
        KKIKreirajEvidencijaOtkupa kkeo = new KKIKreirajEvidencijaOtkupa(new FrmKreirajEvidencijaOtkupa());
        kontroleri.put(KKIKreirajEvidencijaOtkupa.class, kkeo);
        kkeo.otvoriFormu();
        
        if(kontroleri.containsKey(KKIGlavnaForma.class))
            kontroleri.get(KKIGlavnaForma.class).sakrijFormu();
    }
    
    public void zatvoriFrmKreirajEvidencijaOtkupa() {
        if(kontroleri.containsKey(KKIKreirajEvidencijaOtkupa.class))
            kontroleri.remove(KKIKreirajEvidencijaOtkupa.class);
        
        if(kontroleri.containsKey(KKIGlavnaForma.class))
            kontroleri.get(KKIGlavnaForma.class).prikaziFormu();
    }
    */
}
