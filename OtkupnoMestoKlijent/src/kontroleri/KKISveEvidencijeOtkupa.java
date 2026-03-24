package kontroleri;

import domen.EvidencijaOtkupa;
import domen.Klijent;
import domen.OpstaDomenskaKlasa;
import domen.StavkaEvidencije;
import domen.Zaposleni;
import forme.FrmEvidencijaOtkupa;
import forme.FrmSveEvidencijeOtkupa;
import forme.StatusLabela;
import forme.TipForme;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import kontroleri.callback.Callback;
import tablemodel.TableModelEvidencijeOtkupa;

/**
 *
 * @author igor
 */
public class KKISveEvidencijeOtkupa extends OpstiKontrolerKI<FrmSveEvidencijeOtkupa> implements Callback {

    private List<EvidencijaOtkupa> evidencije;
    private List<Zaposleni> zaposleni;
    private List<Klijent> klijenti;
    private StatusLabela statusLabela;
    
    public KKISveEvidencijeOtkupa(FrmSveEvidencijeOtkupa forma) {
        super(forma);
        this.statusLabela = new StatusLabela(forma.getLblStatus());
    }

    @Override
    public void pripremiFormu() {
        forma.setLocationRelativeTo(null);
        ucitajZaposlene();
        ucitajKlijente();
        ucitajEvidencije();
    }
    
    private void ucitajZaposlene() {
        try {
            zaposleni = Komunikacija.getInstance().vratiZaposlene();
            popuniCBZaposleni();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(forma, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ucitajKlijente() {
        try {
            klijenti = Komunikacija.getInstance().vratiKlijente(new Klijent());
            popuniCBKlijenti();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(forma, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ucitajEvidencije() {
        try {
            Klijent kriterijumKlijent = (Klijent) forma.getCbKlijent().getSelectedItem();
            Zaposleni kriterijumZaposleni = (Zaposleni) forma.getCbZaposleni().getSelectedItem();
            EvidencijaOtkupa kriterijum = new EvidencijaOtkupa();
            kriterijum.setKlijent(kriterijumKlijent);
            kriterijum.setZaposleni(kriterijumZaposleni);
            evidencije = Komunikacija.getInstance().vratiEvidencije(kriterijum);
            popuniTabelu();
            
            if(evidencije.isEmpty())
                statusLabela.greska("Sistem ne može da nadje evidencije otkupa po zadatim kriterijumima.");
            else if(kriterijumKlijent != null || kriterijumZaposleni != null)
                statusLabela.uspeh("Sistem je našao evidencije otkupa po zadatim kriterijumima.");
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    private void popuniCBKlijenti() {
        forma.getCbKlijent().removeAllItems();
        for(Klijent klijent : klijenti) {
            forma.getCbKlijent().addItem(klijent);
        }
        forma.getCbKlijent().setSelectedIndex(-1);
    }
    
    private void popuniCBZaposleni() {
        forma.getCbZaposleni().removeAllItems();
        for(Zaposleni zaposleni : zaposleni) {
            forma.getCbZaposleni().addItem(zaposleni);
        }
        forma.getCbZaposleni().setSelectedIndex(-1);
    }
    
    private void popuniTabelu() {
        forma.getTblEvidencijeOtkupa().setModel(new TableModelEvidencijeOtkupa(evidencije));
    }

    @Override
    public void addActionListeners() {
        forma.getCbKlijent().addActionListener(e -> ucitajEvidencije());
        forma.getCbZaposleni().addActionListener(e -> ucitajEvidencije());
        forma.getBtnSviKlijenti().addActionListener(e -> osveziKlijente());
        forma.getBtnSviZaposleni().addActionListener(e -> osveziZaposlene());
        forma.getBtnDetalji().addActionListener(e -> detaljiEvidencije());
        forma.getBtnObrisi().addActionListener(e -> obrisiEvidenciju());
        forma.getBtnDodaj().addActionListener(e -> dodajEvidenciju());
    }
    
    private void osveziKlijente() {
        forma.getCbKlijent().setSelectedIndex(-1);
        ucitajEvidencije();
    }
    
    private void osveziZaposlene() {
        forma.getCbZaposleni().setSelectedIndex(-1);
        ucitajEvidencije();
    }
    
    private void detaljiEvidencije() {
        int red = forma.getTblEvidencijeOtkupa().getSelectedRow();
        if(red == -1) return;
        
        EvidencijaOtkupa eo = evidencije.get(red);
        
        try {
            eo = Komunikacija.getInstance().pretraziEvidenciju(eo);
            
            statusLabela.uspeh("Sistem je našao evidenciju otkupa.");
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
            return;
        }
        
        koordinator.otvori(new KKIEvidencijaOtkupa(new FrmEvidencijaOtkupa(), TipForme.IZMENA, eo), true);
    }
    
    private void obrisiEvidenciju() {
        int red = forma.getTblEvidencijeOtkupa().getSelectedRow();
        if(red == -1) return;
        
        int odgovor = JOptionPane.showConfirmDialog(forma, "Da li ste sigurni da želite da obrišete selektovane evidencije?", "", JOptionPane.YES_NO_OPTION);
        if(odgovor != JOptionPane.YES_OPTION) return;
        
        EvidencijaOtkupa evidencija = evidencije.get(red);
        
        try {
            Komunikacija.getInstance().obrisiEvidenciju(evidencija);
            statusLabela.uspeh("Sistem je obrisao evidenciju otkupa.");
            ucitajEvidencije();
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    private void dodajEvidenciju() {
        koordinator.otvori(new KKIEvidencijaOtkupa(new FrmEvidencijaOtkupa(), TipForme.KREIRANJE, null), true);
    }

    @Override
    public void preuzmi(OpstaDomenskaKlasa odk) {
        ucitajEvidencije();
        ucitajKlijente();
        ucitajZaposlene();
    }
    
}
