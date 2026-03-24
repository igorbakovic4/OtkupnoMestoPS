package main;

import domen.Zaposleni;
import forme.FrmGlavna;
import forme.FrmLogin;
import kontroleri.KKIGlavnaForma;
import kontroleri.KKILogin;

/**
 *
 * @author igor
 */
public class Start {
    public static void main(String[] args) {
        koordinator.KoordinatorOM.getInstance().otvori(new KKILogin(new FrmLogin()), false);
        /*Zaposleni z = new Zaposleni(1, "Igor", "Bakovic", "igor", "123", 0, "dasda", "52352");
        koordinator.KoordinatorOM.getInstance().setKorisnik(z);
        koordinator.KoordinatorOM.getInstance().otvori(new KKIGlavnaForma(new FrmGlavna()), false);*/
        //koordinator.Koordinator.getInstance().otvoriFrmKreirajKlijent();
        //koordinator.Koordinator.getInstance().otvoriFrmKreirajEvidencijaOtkupa();
    }
   
}
