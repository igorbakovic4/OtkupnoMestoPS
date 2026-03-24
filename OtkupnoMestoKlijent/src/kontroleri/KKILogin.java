package kontroleri;

import domen.Zaposleni;
import forme.FrmGlavna;
import forme.FrmLogin;
import java.io.IOException;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author igor
 */
public class KKILogin extends OpstiKontrolerKI<FrmLogin>{

    public KKILogin(FrmLogin forma) {
        super(forma);
    }
    
    
    @Override
    public void pripremiFormu() {
        forma.setLocationRelativeTo(null);
        forma.setResizable(false);
    }

    @Override
    public void addActionListeners() {
        forma.getBtnPrijava().addActionListener(e -> prijava());
    }
    
    private void prijava() {
                
        String korisnickoIme = forma.getTxtKorisnickoIme().getText().trim();
        String lozinka = String.valueOf(forma.getTxtLozinka().getPassword());

        if(korisnickoIme.isEmpty() || lozinka.isEmpty()) {
            JOptionPane.showMessageDialog(forma, "Sva polja moraju biti popunjena!", "Greška", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Zaposleni korisnik = new Zaposleni(korisnickoIme,lozinka);

        try {
            korisnik = Komunikacija.getInstance().prijava(korisnik);

            koordinator.setKorisnik(korisnik);
            JOptionPane.showMessageDialog(forma,"Korisničko ime i šifra su ispravni.");

            koordinator.otvori(new KKIGlavnaForma(new FrmGlavna()), false);
            forma.dispose();

        } catch (IOException ex) {
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(forma, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }

    }

    @Override
    public void zatvoriFormu() {
        System.exit(0);
    }
    
    
    
}
