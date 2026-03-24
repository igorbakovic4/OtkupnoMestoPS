package kontroleri;

import domen.OpstaDomenskaKlasa;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import kontroleri.callback.Callback;
import koordinator.Koordinator;
import koordinator.KoordinatorOM;

/**
 *
 * @author igor
 * @param <T>
 */
public abstract class OpstiKontrolerKI<T extends javax.swing.JFrame> {
    
    protected final T forma;
    protected final Koordinator koordinator;
    protected OpstiKontrolerKI<?> roditelj;

    public OpstiKontrolerKI(T forma) {
        this.forma = forma;
        this.koordinator = KoordinatorOM.getInstance();
        podesiZatvaranjeForme();
    }
    
    private void podesiZatvaranjeForme() {
        forma.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        forma.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                zatvoriFormu();
            }
            
        });
    }
    
    public void zatvoriFormu() {
        OpstaDomenskaKlasa odk = getDomenskiObjekat();
        forma.dispose();
        koordinator.ukloniKontroler(this);
        
        if(roditelj != null) {
            if(roditelj instanceof Callback cb) {
                cb.preuzmi(odk);
            }
            koordinator.aktivirajRoditelja(roditelj);
        }
    }

    public void setRoditelj(OpstiKontrolerKI<?> roditelj) {
        this.roditelj = roditelj;
    }
    
    public final void otvoriFormu() {
        pripremiFormu();
        addActionListeners();
        prikaziFormu();
    }
    
    public abstract void pripremiFormu();
    public abstract void addActionListeners();
    
    public void prikaziFormu() {
        forma.setVisible(true);
    }
    
    public void sakrijFormu() {
        forma.setLocationRelativeTo(null);
        forma.setVisible(false);
    }
    
    public void onemoguciFormu() {
        forma.setEnabled(false);
    }
    
    public void omoguciFormu() {
        forma.setEnabled(true);
    }
    
    protected OpstaDomenskaKlasa getDomenskiObjekat() {return null;}
    protected boolean napuniDomenskiObjekatIzGrafickog() {return false;}
    protected void napuniGrafickiObjekatIzDomenskog() {}
    protected void isprazniGrafickiObjekat() {}
    
}
