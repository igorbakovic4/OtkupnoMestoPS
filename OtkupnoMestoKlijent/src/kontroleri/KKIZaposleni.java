package kontroleri;

import domen.Zaposleni;
import forme.FrmZaposleni;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author igor
 */
public class KKIZaposleni extends OpstiKontrolerKI<FrmZaposleni>{

    private Zaposleni korisnik;
    
    public KKIZaposleni(FrmZaposleni forma) {
        super(forma);
    }

    @Override
    public void pripremiFormu() {
        korisnik = koordinator.getKorisnik();
        napuniGrafickiObjekatIzDomenskog();
        forma.setLocationRelativeTo(null);
    }

    @Override
    public void addActionListeners() {
        forma.getBtnSacuvajIzmene().addActionListener(e -> izmenaPodataka());
    }
    
    private void izmenaPodataka() {
        try {
            int odgovor = JOptionPane.showConfirmDialog(forma, "Da li ste sigurni da želite da sačuvate izmene?", "Potvrda", JOptionPane.YES_NO_OPTION);
            if(odgovor != JOptionPane.YES_OPTION) return;

            if(!napuniDomenskiObjekatIzGrafickog()) return;
            Komunikacija.getInstance().izmeniZaposlenog(korisnik);
            
            koordinator.setKorisnik(korisnik);
            ((KKIGlavnaForma) roditelj).postaviIme();

            JOptionPane.showMessageDialog(forma, "Podaci uspešno izmenjeni.");
        
    } catch(Exception ex) {
        JOptionPane.showMessageDialog(forma, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
    }
    }
    
    @Override
    protected boolean napuniDomenskiObjekatIzGrafickog() {
        String ime = forma.getTxtIme().getText().trim();
        String prezime = forma.getTxtPrezime().getText().trim();
        String korisnickoIme = forma.getTxtKorisnickoIme().getText().trim();
        String lozinka = forma.getTxtLozinka().getText().trim();
        String mejl = forma.getTxtMejl().getText().trim();
        String telefon = forma.getTxtTelefon().getText().trim();

        if(ime.isEmpty() || prezime.isEmpty() || korisnickoIme.isEmpty() || lozinka.isEmpty()) {
            JOptionPane.showMessageDialog(forma, "Sva polja moraju biti popunjena!", "Greška", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        korisnik.setIdZaposleni(koordinator.getKorisnik().getIdZaposleni());
        korisnik.setIme(ime);
        korisnik.setPrezime(prezime);
        korisnik.setKorisnickoIme(korisnickoIme);
        korisnik.setLozinka(lozinka);
        korisnik.setMejl(mejl);
        korisnik.setTelefon(telefon);
        return true;
    }

    @Override
    protected void napuniGrafickiObjekatIzDomenskog() {
        forma.getTxtIme().setText(korisnik.getIme());
        forma.getTxtPrezime().setText(korisnik.getPrezime());
        forma.getTxtKorisnickoIme().setText(korisnik.getKorisnickoIme());
        forma.getTxtLozinka().setText(korisnik.getLozinka());
        forma.getTxtMejl().setText(korisnik.getMejl());
        forma.getTxtTelefon().setText(korisnik.getTelefon());
        forma.getTxtSatnica().setText(korisnik.getSatnica() + "");
    }
    
    
    
}
