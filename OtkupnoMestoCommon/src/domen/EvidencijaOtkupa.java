package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author igor
 */
public class EvidencijaOtkupa implements OpstaDomenskaKlasa, Serializable {
    
    private int idEvidencijaOtkupa;
    private LocalDate datum;
    private double ukupanIznos;
    private Klijent klijent;
    private Zaposleni zaposleni;
    private List<StavkaEvidencije> stavkeEvidencije;

    public EvidencijaOtkupa() {
    }

    public EvidencijaOtkupa(int idEvidencijaOtkupa, LocalDate datum, double ukupanIznos, Klijent klijent, Zaposleni zaposleni, List<StavkaEvidencije> stavkeEvidencije) {
        this.idEvidencijaOtkupa = idEvidencijaOtkupa;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.klijent = klijent;
        this.zaposleni = zaposleni;
        this.stavkeEvidencije = stavkeEvidencije;
    }

    public int getIdEvidencijaOtkupa() {
        return idEvidencijaOtkupa;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public List<StavkaEvidencije> getStavkeEvidencije() {
        return stavkeEvidencije;
    }

    public void setIdEvidencijaOtkupa(int idEvidencijaOtkupa) {
        this.idEvidencijaOtkupa = idEvidencijaOtkupa;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public void setStavkeEvidencije(List<StavkaEvidencije> stavkeEvidencije) {
        this.stavkeEvidencije = stavkeEvidencije;
    }

    @Override
    public String vratiImeKlase() {
        return "EvidencijaOtkupa";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "NULL, '" + datum + "', " + ukupanIznos + ", " + 
           zaposleni.getIdZaposleni() + ", " + klijent.getIdKlijent();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "datum='" + datum + "'" +
           ", ukupnaCena=" + ukupanIznos +
           ", idZaposleni=" + zaposleni.getIdZaposleni() +
           ", idKlijent=" + klijent.getIdKlijent();
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "EvidencijaOtkupa.idEvidencijaOtkupa = " + idEvidencijaOtkupa;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        String uslov = "JOIN Klijent ON Klijent.idKlijent = EvidencijaOtkupa.idKlijent JOIN Zaposleni ON Zaposleni.idZaposleni = EvidencijaOtkupa.idZaposleni WHERE ";
        uslov += (klijent != null) ? "EvidencijaOtkupa.idKlijent = " + klijent.getIdKlijent() : "1=1";
        uslov += " AND ";
        uslov += (zaposleni != null) ? "EvidencijaOtkupa.idZaposleni = " + zaposleni.getIdZaposleni() : "1=1";
        return uslov;
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            idEvidencijaOtkupa = rs.getInt(1);
            datum = rs.getDate(2).toLocalDate();
            ukupanIznos = rs.getDouble(3);
            klijent = new Klijent(
                    rs.getInt(6),
                    rs.getString(7),
                    rs.getString(8),
                    rs.getString(9),
                    rs.getString(10),
                    rs.getString(11),
                    new Mesto(
                            rs.getInt(12),
                            ""
                    ));
            zaposleni = new Zaposleni(
                    rs.getInt(13), 
                    rs.getString(14), 
                    rs.getString(15), 
                    rs.getString(16), 
                    rs.getString(17), 
                    rs.getDouble(18), 
                    rs.getString(19), 
                    rs.getString(20));
            return true;
        } catch (SQLException ex) {
            System.out.println("Greska pri punjenju.");
            return false;
        }
    }

    
    
}
