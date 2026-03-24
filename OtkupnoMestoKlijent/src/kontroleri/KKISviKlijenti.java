package kontroleri;

import domen.Klijent;
import domen.Mesto;
import domen.OpstaDomenskaKlasa;
import forme.FrmKlijent;
import forme.FrmSviKlijenti;
import forme.StatusLabela;
import forme.TipForme;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import kontroleri.callback.Callback;
import tablemodel.TableModelKlijenti;

/**
 *
 * @author igor
 */
public class KKISviKlijenti extends OpstiKontrolerKI<FrmSviKlijenti> implements Callback {

    private List<Mesto> mesta;
    private List<Klijent> klijenti;
    private StatusLabela statusLabela;
    
    public KKISviKlijenti(FrmSviKlijenti forma) {
        super(forma);
        this.statusLabela = new StatusLabela(forma.getLblStatus());
    }

    @Override
    public void pripremiFormu() {
        forma.setLocationRelativeTo(null);
        ucitajMesta();
        ucitajKlijente();
    }
    
    private void ucitajMesta() {
        try {
            
            mesta = Komunikacija.getInstance().vratiSvaMesta();
            
            for(Mesto m : mesta) {
                forma.getCbMesta().addItem(m);
            }
            
            forma.getCbMesta().setSelectedIndex(-1);
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    private void ucitajKlijente() {
        try {
            Mesto kriterujumMesto = (Mesto) forma.getCbMesta().getSelectedItem();
            String kriterujumIme = forma.getTxtIme().getText().trim();
            Klijent kriterijum = new Klijent();
            kriterijum.setMesto(kriterujumMesto);
            kriterijum.setIme(kriterujumIme);
            
            klijenti = Komunikacija.getInstance().vratiKlijente(kriterijum);
            
            if(klijenti.isEmpty()) {
                statusLabela.greska("Sistem ne može da nadje klijente po zadatim kriterijumima.");
            } else {
                statusLabela.uspeh("Sistem je našao klijente po zadatim kriterijumima.");
            }
            popuniTabelu();
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
            klijenti = new ArrayList<>();
            popuniTabelu();
        }
    }
    
    private void popuniTabelu() {
        forma.getTblKlijenti().setModel(new TableModelKlijenti(klijenti));
    }

    @Override
    public void addActionListeners() {
        forma.getCbMesta().addActionListener(e -> ucitajKlijente());
        forma.getBtnSvaMesta().addActionListener(e -> prikaziSve());
        forma.getBtnIzmeni().addActionListener(e -> frmIzmenaKlijenta());
        forma.getBtnObrisi().addActionListener(e -> obrisiKlijenta());
        forma.getTxtIme().addKeyListener(vratiKeyListener());
    }
    
    private void prikaziSve() {
        forma.getCbMesta().setSelectedIndex(-1);
        ucitajKlijente();
    }
    
    private void frmIzmenaKlijenta() {
        if(!validnaSelekcija()) return;
        
        Klijent selektovani = klijenti.get(forma.getTblKlijenti().getSelectedRow());

        try {
            selektovani = Komunikacija.getInstance().pretraziKlijenta(selektovani);
            statusLabela.uspeh("Sistem je našao klijenta.");
        } catch (Exception ex) {
            statusLabela.greska(ex.getMessage());
            return;
        }
        
        koordinator.otvori(new KKIKlijent(new FrmKlijent(), TipForme.IZMENA, selektovani), true);
    }
    
    private boolean validnaSelekcija() {
        if(forma.getTblKlijenti().getSelectedRowCount() != 1) {
                statusLabela.greska("Morate izabrati tačno jednog klijenta.");
                return false;
            }
        return true;
    }
    
    private void obrisiKlijenta() {
        try {
            if(!validnaSelekcija()) return;
            
            Klijent klijent = klijenti.get(forma.getTblKlijenti().getSelectedRow());
            klijent = Komunikacija.getInstance().pretraziKlijenta(klijent);
            
            if(klijent == null) {
                statusLabela.greska("Sistem ne može da nadje klijenta.");
                return;
            }
            else statusLabela.uspeh("Sistem je našao klijenta.");
            
            int odgovor = JOptionPane.showConfirmDialog(forma, "Da li ste sigurni da želite da izbrišete klijenta: " 
                    + klijent.getIme() + " " + klijent.getPrezime() + "?", "Potvrda", JOptionPane.YES_NO_OPTION);
            if(odgovor == JOptionPane.NO_OPTION) return;
            
            Komunikacija.getInstance().obrisiKlijenta(klijent);
            klijenti.remove(klijent);
            statusLabela.uspeh("Sistem je obrisao klijenta.");
            popuniTabelu();
            
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    private KeyListener vratiKeyListener() {
        return new KeyListener() {
            @Override
            public void keyTyped(KeyEvent ke) {
            }

            @Override
            public void keyPressed(KeyEvent ke) {
            }

            @Override
            public void keyReleased(KeyEvent ke) {
                ucitajKlijente();
            }
        };
    }

    @Override
    public void preuzmi(OpstaDomenskaKlasa odk) {
        ucitajKlijente();
    }
    
}
