package kontroleri;

import domen.Klijent;
import domen.Mesto;
import domen.OpstaDomenskaKlasa;
import forme.FrmKlijent;
import forme.StatusLabela;
import forme.TipForme;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import kontroleri.callback.Callback;

/**
 *
 * @author igor
 */
public class KKIKlijent extends OpstiKontrolerKI<FrmKlijent> {

    private TipForme tip;
    private List<Mesto> mesta;
    private Klijent klijent;
    private StatusLabela statusLabela;
    
    public KKIKlijent(FrmKlijent forma, TipForme tip, Klijent klijent) {
        super(forma);
        this.tip = tip;
        this.klijent = (klijent != null) ? klijent : new Klijent();
        this.statusLabela = new StatusLabela(forma.getLblStatus());
    }
    
    @Override
    public void pripremiFormu() {
        forma.setLocationRelativeTo(null);
        forma.setResizable(false);
        
        popuniCBMesta();
        
        if(tip == TipForme.IZMENA && klijent != null) {
            napuniGrafickiObjekatIzDomenskog();
            forma.getLblNaslov().setText("Izmena klijenta");
        }
    }
    
    private void popuniCBMesta() {
        try {
            
            mesta = Komunikacija.getInstance().vratiSvaMesta();
            
            for(Mesto m : mesta) {
                forma.getCbMesta().addItem(m);
            }
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }

    @Override
    public void addActionListeners() {
        forma.getBtnSacuvaj().addActionListener(e -> sacuvaj());
    }
    
    private void sacuvaj() {
        if(tip == TipForme.KREIRANJE) dodajKlijenta();
        else izmeniKlijenta();
    }
    
    private void dodajKlijenta() {
        if(!napuniDomenskiObjekatIzGrafickog()) return;
        try {
        
            klijent = Komunikacija.getInstance().dodajKlijenta(klijent);
            
            if(roditelj instanceof Callback)
                zatvoriFormu();
            else {
                isprazniGrafickiObjekat();
                statusLabela.uspeh("Sistem je zapamtio klijenta.");
            }
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    private void izmeniKlijenta() {
        try {
            int odgovor = JOptionPane.showConfirmDialog(forma, "Da li ste sigurni da želite da izmenite klijenta?", "Potvrda", JOptionPane.YES_NO_OPTION);
            if(odgovor != JOptionPane.YES_OPTION) return;
            
            if(!napuniDomenskiObjekatIzGrafickog()) return;
            Komunikacija.getInstance().izmeniKlijenta(klijent);
            
            statusLabela.uspeh("Sistem je zapamtio klijenta.");
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    @Override
    protected OpstaDomenskaKlasa getDomenskiObjekat() {
        return klijent;
    }
    
    @Override
    protected boolean napuniDomenskiObjekatIzGrafickog() {
        String ime = forma.getTxtIme().getText().trim();
        String prezime = forma.getTxtPrezime().getText().trim();
        String brojRacuna = forma.getTxtBrojRacuna().getText().trim();
        String mejl = forma.getTxtMejl().getText().trim();
        String telefon = forma.getTxtTelefon().getText().trim();
        
        if(ime.isEmpty() || prezime.isEmpty() || brojRacuna.isEmpty() || mejl.isEmpty() || telefon.isEmpty()) {
            statusLabela.greska("Sva polja moraju biti popunjena.");
            return false;
        }
        
        Mesto mesto = (Mesto) forma.getCbMesta().getSelectedItem();
        
        klijent.setIme(ime);
        klijent.setPrezime(prezime);
        klijent.setBrojRacuna(brojRacuna);
        klijent.setMejl(mejl);
        klijent.setTelefon(telefon);
        klijent.setMesto(mesto);
        return true;
    }
    
    @Override
    protected void napuniGrafickiObjekatIzDomenskog() {
        forma.getTxtIme().setText(klijent.getIme());
        forma.getTxtPrezime().setText(klijent.getPrezime());
        forma.getTxtBrojRacuna().setText(klijent.getBrojRacuna());
        forma.getTxtMejl().setText(klijent.getMejl());
        forma.getTxtTelefon().setText(klijent.getTelefon());
        forma.getCbMesta().setSelectedItem(klijent.getMesto());
    }

    @Override
    protected void isprazniGrafickiObjekat() {
        forma.getTxtIme().setText("");
        forma.getTxtPrezime().setText("");
        forma.getTxtBrojRacuna().setText("");
        forma.getTxtMejl().setText("");
        forma.getTxtTelefon().setText("");
        forma.getCbMesta().setSelectedIndex(0);
    }

}
