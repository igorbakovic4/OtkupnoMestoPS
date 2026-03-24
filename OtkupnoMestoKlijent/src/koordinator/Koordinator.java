package koordinator;

import domen.Zaposleni;
import kontroleri.OpstiKontrolerKI;

/**
 *
 * @author igor
 */
public interface Koordinator {
    Zaposleni getKorisnik();
    void setKorisnik(Zaposleni z);
    public void ukloniKontroler(OpstiKontrolerKI kontroler);
    public void aktivirajRoditelja(OpstiKontrolerKI roditelj);
    public void otvori(OpstiKontrolerKI kontroler, boolean isDialog);
}
