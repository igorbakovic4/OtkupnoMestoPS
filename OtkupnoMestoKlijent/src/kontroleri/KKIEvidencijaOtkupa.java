package kontroleri;

import domen.EvidencijaOtkupa;
import domen.Klijent;
import domen.OpstaDomenskaKlasa;
import domen.StavkaEvidencije;
import forme.FrmEvidencijaOtkupa;
import forme.FrmKlijent;
import forme.FrmStavkaEvidencije;
import forme.StatusLabela;
import forme.TipForme;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import kontroleri.callback.Callback;
import tablemodel.TableModelStavke;

/**
 *
 * @author igor
 */
public class KKIEvidencijaOtkupa extends OpstiKontrolerKI<FrmEvidencijaOtkupa> implements Callback {

    private EvidencijaOtkupa evidencija;
    private TipForme tip;
    private List<Klijent> klijenti;
    private List<StavkaEvidencije> stavke;
    private StatusLabela statusLabela;
    
    public KKIEvidencijaOtkupa(FrmEvidencijaOtkupa forma, TipForme tip, EvidencijaOtkupa evidencija) {
        super(forma);
        this.tip = tip;
        this.stavke = (evidencija != null) ? evidencija.getStavkeEvidencije() : new ArrayList<>();
        this.evidencija = (evidencija != null) ? evidencija : new EvidencijaOtkupa();
        this.statusLabela = new StatusLabela(forma.getLblStatus());
    }

    @Override
    public void pripremiFormu() {
        forma.setLocationRelativeTo(null);
        pripremiPolja();
        
        if(tip == TipForme.IZMENA && evidencija != null)
            napuniGrafickiObjekatIzDomenskog();
    }
    
    private void pripremiPolja() {
        podesiZaposlenog();
        podesiDatum();
        ucitajKlijente();
        popuniCBKlijenti();
        popuniTabelu();
    }
    
    private void podesiZaposlenog() {
        String zaposleni = koordinator.getKorisnik().getIme() + " " + koordinator.getKorisnik().getPrezime();
        forma.getTxtZaposleni().setText(zaposleni);
    }
    
    private void ucitajKlijente() {
        try {
            klijenti = Komunikacija.getInstance().vratiKlijente(new Klijent());
        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }
    
    private void popuniCBKlijenti() {
        forma.getCbKlijenti().removeAllItems();
        for(Klijent klijent : klijenti) {
            forma.getCbKlijenti().addItem(klijent);
        }
        forma.getCbKlijenti().setSelectedIndex(-1);
    }

    private void podesiDatum() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy.");
        String datum = sdf.format(new Date());
        forma.getTxtDatum().setText(datum);
    }
    
    private void popuniTabelu() {
        forma.getTblStavke().setModel(new TableModelStavke(stavke));
    }
    
    @Override
    public void addActionListeners() {
        forma.getBtnNoviKlijent().addActionListener(e -> frmNoviKlijent());
        forma.getBtnDodajStavku().addActionListener(e -> frmNovaStavka());
        forma.getBtnUkloniSelektovano().addActionListener(e -> ukloniSelektovano());
        forma.getBtnIsprazniTabelu().addActionListener(e -> isprazniTabelu());
        forma.getBtnSacuvajEvidenciju().addActionListener(e -> sacuvajEvidenciju());
    }
    
    private void frmNoviKlijent() {
        koordinator.otvori(new KKIKlijent(new FrmKlijent(), TipForme.KREIRANJE, null), true);
    }
    
    private void frmNovaStavka() {
        koordinator.otvori(new KKIStavkaEvidencije(new FrmStavkaEvidencije()), true);
    }
    
    private void ukloniSelektovano() {
        int[] selektovaniRedovi = forma.getTblStavke().getSelectedRows();
    
        if(selektovaniRedovi.length == 0) return;
        
        for(int i = selektovaniRedovi.length - 1; i >= 0; i--) {
            stavke.remove(selektovaniRedovi[i]);
        }

        popuniTabelu();
        unesiUkupno();
    }
    
    private void isprazniTabelu() {
        stavke.clear();
        popuniTabelu();
        unesiUkupno();
    }
    
    private void sacuvajEvidenciju() {
        if(stavke.isEmpty()) {
            statusLabela.greska("Evidencija mora imati bar jednu stavku.");
            return;
        }

        Klijent klijent = (Klijent) forma.getCbKlijenti().getSelectedItem();
        if(klijent == null) {
            statusLabela.greska("Morate izabrati klijenta.");
            return;
        }

        try {
            double ukupno = stavke.stream().mapToDouble(s -> s.getCenaStavke()).sum();

            if(tip == TipForme.KREIRANJE) {
                EvidencijaOtkupa eo = new EvidencijaOtkupa(
                    0, LocalDate.now(), ukupno, klijent, koordinator.getKorisnik(), stavke
                );
                Komunikacija.getInstance().dodajEvidenciju(eo);
            } else {
                evidencija.setKlijent(klijent);
                evidencija.setUkupanIznos(ukupno);
                evidencija.setStavkeEvidencije(stavke);
                Komunikacija.getInstance().izmeniEvidenciju(evidencija);
            }
            statusLabela.uspeh("Sistem je zapamtio evidenciju otkupa.");
            if(tip == TipForme.KREIRANJE)
                isprazniGrafickiObjekat();

        } catch(Exception ex) {
            statusLabela.greska(ex.getMessage());
        }
    }

    @Override
    public void preuzmi(OpstaDomenskaKlasa odk) {
        if(odk == null) return;
        switch (odk) {
            case Klijent k -> {
                ucitajKlijente();
                popuniCBKlijenti();
                forma.getCbKlijenti().setSelectedItem(k);
            }
            case StavkaEvidencije se -> {
                stavke.add(se);
                popuniTabelu();
                unesiUkupno();
            }
            default -> {
            }
        }
    }
    
    private void unesiUkupno() {
        forma.getTxtUkupanIznos().setText(stavke.stream().mapToDouble(s -> s.getCenaStavke()).sum() + "");
    }
    
    @Override
    protected void napuniGrafickiObjekatIzDomenskog() {
        forma.getCbKlijenti().setSelectedItem(evidencija.getKlijent());
        forma.getTxtZaposleni().setText(evidencija.getZaposleni().getIme() + " " + evidencija.getZaposleni().getPrezime());
        stavke = evidencija.getStavkeEvidencije();
        popuniTabelu();
        unesiUkupno();
    }

    @Override
    protected void isprazniGrafickiObjekat() {
        isprazniTabelu();
        popuniCBKlijenti();
    }
    
    @Override
    protected OpstaDomenskaKlasa getDomenskiObjekat() {
        return evidencija;
    }
    
}
