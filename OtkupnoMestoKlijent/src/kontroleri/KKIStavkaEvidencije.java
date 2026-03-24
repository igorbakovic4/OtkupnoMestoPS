package kontroleri;

import domen.OpstaDomenskaKlasa;
import domen.Proizvod;
import domen.StavkaEvidencije;
import forme.FrmStavkaEvidencije;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import konfiguracija.Konfiguracija;

/**
 *
 * @author igor
 */
public class KKIStavkaEvidencije extends OpstiKontrolerKI<FrmStavkaEvidencije> {

    private List<Proizvod> proizvodi;
    private StavkaEvidencije stavka;
    
    public KKIStavkaEvidencije(FrmStavkaEvidencije forma) {
        super(forma);
    }

    @Override
    public void pripremiFormu() {
        forma.setLocationRelativeTo(null);
        forma.setResizable(false);
        
        ucitajProizvode();
    }
    
    private void ucitajProizvode() {
        try {
            
            proizvodi = Komunikacija.getInstance().vratiProizvode();
            popuniCBProizvodi();
            
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(forma, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void popuniCBProizvodi() {
        forma.getCbProizvodi().removeAllItems();
        for(Proizvod proizvod : proizvodi) {
            forma.getCbProizvodi().addItem(proizvod);
        }
    }

    @Override
    public void addActionListeners() {
        forma.getCbProizvodi().addActionListener(e -> podesiPolja());
        forma.getTxtKolicina().addKeyListener(vratiKeyListener());
        forma.getTxtBrojGajbi().addKeyListener(vratiKeyListener());
        forma.getBtnDodajStavku().addActionListener(e -> dodajStavku());
    }
    
    private void podesiPolja() {
        Proizvod p = (Proizvod) forma.getCbProizvodi().getSelectedItem();
        forma.getTxtCena().setText(p.getCena() + "");
        
        try {
            double kolicina = Double.parseDouble(forma.getTxtKolicina().getText());
            double brojGajbi = Double.parseDouble(forma.getTxtBrojGajbi().getText());
            forma.getTxtIznos().setText(kolicina * p.getCena() - Konfiguracija.TEZINA_GAJBE * brojGajbi + "");
        } catch(NumberFormatException ex) {
            forma.getTxtIznos().setText("");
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
                podesiPolja();
            }
        };
    }
    
    private void dodajStavku() {
        if(!napuniDomenskiObjekatIzGrafickog()) return;
        zatvoriFormu();
    }

    @Override
    protected OpstaDomenskaKlasa getDomenskiObjekat() {
        return stavka;
    }

    @Override
    protected boolean napuniDomenskiObjekatIzGrafickog() {
        Proizvod proizvod = (Proizvod) forma.getCbProizvodi().getSelectedItem();
        if(proizvod == null) {
            JOptionPane.showMessageDialog(forma, "Morate izabrati proizvod.", "Greška", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        double kolicinaBruto;
        double brojGajbi;

        try {
            kolicinaBruto = Double.parseDouble(forma.getTxtKolicina().getText().trim());
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(forma, "Količina mora biti broj.", "Greška", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try {
            brojGajbi = Double.parseDouble(forma.getTxtBrojGajbi().getText().trim());
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(forma, "Broj gajbi mora biti broj.", "Greška", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if(kolicinaBruto <= 0 || brojGajbi <= 0) {
            JOptionPane.showMessageDialog(forma, "Količina i broj gajbi moraju biti veći od nule.", "Greška", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        double kolicinaTara = Konfiguracija.TEZINA_GAJBE * brojGajbi;
        double kolicinaNeto = kolicinaBruto - kolicinaTara;
        double cenaStavke = kolicinaNeto * proizvod.getCena();

        stavka = new StavkaEvidencije(0, 0, kolicinaBruto, kolicinaTara, kolicinaNeto, proizvod.getCena(), cenaStavke, proizvod);
        return true;
    }
}
