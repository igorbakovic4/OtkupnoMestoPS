package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.Objects;
import java.sql.Time;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalTime;

/**
 *
 * @author igor
 */
public class ZapTO implements OpstaDomenskaKlasa, Serializable {
    
    private Zaposleni zaposleni;
    private TerminOtkupa terminOtkupa;
    private LocalDate datum;

    public ZapTO() {
    }

    public ZapTO(Zaposleni zaposleni, TerminOtkupa terminOtkupa, LocalDate datum) {
        this.zaposleni = zaposleni;
        this.terminOtkupa = terminOtkupa;
        this.datum = datum;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public TerminOtkupa getTerminOtkupa() {
        return terminOtkupa;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public void setTerminOtkupa(TerminOtkupa terminOtkupa) {
        this.terminOtkupa = terminOtkupa;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    @Override
    public String toString() {
        return datum.toString() + " | " + terminOtkupa.getVremePocetka().toString() + "-" + terminOtkupa.getVremeZavrsetka().toString();
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ZapTO other = (ZapTO) obj;
        if (!Objects.equals(this.zaposleni, other.zaposleni)) {
            return false;
        }
        if (!Objects.equals(this.terminOtkupa, other.terminOtkupa)) {
            return false;
        }
        return Objects.equals(this.datum, other.datum);
    }

    @Override
    public String vratiImeKlase() {
        return "ZapTO";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return zaposleni.getIdZaposleni() + ", '" + 
               Time.valueOf(terminOtkupa.getVremePocetka()) + "', '" + 
               Time.valueOf(terminOtkupa.getVremeZavrsetka()) + "', '" + 
               Date.valueOf(datum) + "'";
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "idZaposleni=" + zaposleni.getIdZaposleni() +
               ", vremePocetka='" + Time.valueOf(terminOtkupa.getVremePocetka()) + "'" +
               ", vremeZavrsetka='" + Time.valueOf(terminOtkupa.getVremeZavrsetka()) + "'" +
               ", datum='" + Date.valueOf(datum) + "'";
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idZaposleni = " + zaposleni.getIdZaposleni() +
               " AND vremePocetka = '" + Time.valueOf(terminOtkupa.getVremePocetka()) + "'" +
               " AND vremeZavrsetka = '" + Time.valueOf(terminOtkupa.getVremeZavrsetka()) + "'" +
               " AND datum = '" + Date.valueOf(datum) + "'";
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        return "JOIN TerminOtkupa ON ZapTO.vremePocetka = TerminOtkupa.vremePocetka " +
               "AND ZapTO.vremeZavrsetka = TerminOtkupa.vremeZavrsetka " +
               "JOIN Zaposleni ON ZapTO.idZaposleni = Zaposleni.idZaposleni " +
               "WHERE ZapTO.idZaposleni = " + zaposleni.getIdZaposleni();
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            LocalTime vp = rs.getTime("vremePocetka").toLocalTime();
            LocalTime vz = rs.getTime("vremeZavrsetka").toLocalTime();
            terminOtkupa = new TerminOtkupa(vp, vz);
            zaposleni = new Zaposleni(
                rs.getInt("idZaposleni"),
                rs.getString("ime"),
                rs.getString("prezime"),
                rs.getString("korisnickoIme"),
                rs.getString("sifra"),
                rs.getDouble("satnica"),
                rs.getString("mejl"),
                rs.getString("telefon")
            );
            datum = rs.getDate("datum").toLocalDate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Greska pri punjenju ZapTO: " + ex.getMessage());
            return false;
        }
    }
    
}
