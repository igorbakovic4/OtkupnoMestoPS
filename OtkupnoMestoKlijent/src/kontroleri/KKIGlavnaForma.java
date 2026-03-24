package kontroleri;

import forme.FrmGlavna;
import forme.FrmEvidencijaOtkupa;
import forme.FrmKlijent;
import forme.FrmLogin;
import forme.FrmSveEvidencijeOtkupa;
import forme.FrmSviKlijenti;
import forme.FrmZaposleni;
import forme.TipForme;
import komunikacija.Komunikacija;

/**
 *
 * @author igor
 */
public class KKIGlavnaForma extends OpstiKontrolerKI<FrmGlavna> {

    public KKIGlavnaForma(FrmGlavna forma) {
        super(forma);
    }
    
    @Override
    public void pripremiFormu() {
        postaviIme();
        forma.setLocationRelativeTo(null);
    }

    @Override
    public void addActionListeners() {
        forma.getMiOdjava().addActionListener(e -> odjava());
        forma.getMiNoviKl().addActionListener(e -> frmNoviKlijent());
        forma.getMiKreirajEv().addActionListener(e -> frmKreirajEvidencijaOtkupa());
        forma.getMiPodaci().addActionListener(e -> frmZaposleni());
        forma.getMiPrikazEv().addActionListener(e -> frmPrikazEv());
        forma.getMiPretragaKl().addActionListener(e -> frmSviKlijenti());
    }
    
    private void odjava() {
        try {
            Komunikacija.getInstance().odjava(koordinator.getKorisnik());

        } catch (Exception ex) {
            System.out.println("Greška pri odjavi: " + ex.getMessage());
            
        }
        koordinator.otvori(new KKILogin(new FrmLogin()), false);
        forma.dispose();
    }
    
    private void frmKreirajEvidencijaOtkupa() {
        koordinator.otvori(new KKIEvidencijaOtkupa(new FrmEvidencijaOtkupa(), TipForme.KREIRANJE, null), false);
    }
    
    private void frmNoviKlijent() {
        koordinator.otvori(new KKIKlijent(new FrmKlijent(), TipForme.KREIRANJE, null), false);
    }
    
    private void frmZaposleni() {
        koordinator.otvori(new KKIZaposleni(new FrmZaposleni()), false);
    }
    
    private void frmPrikazEv() {
        koordinator.otvori(new KKISveEvidencijeOtkupa(new FrmSveEvidencijeOtkupa()), false);
    }
    
    private void frmSviKlijenti() {
        koordinator.otvori(new KKISviKlijenti(new FrmSviKlijenti()), false);
    }

    @Override
    public void zatvoriFormu() {
        System.exit(0);
    }
    
    public void postaviIme() {
        forma.getLblKorisnik().setText(koordinator.getKorisnik().getIme() + " " + koordinator.getKorisnik().getPrezime());
    }

}
