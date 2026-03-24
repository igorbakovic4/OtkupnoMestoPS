package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.util.Objects;

/**
 *
 * @author igor
 */
public class TerminOtkupa implements OpstaDomenskaKlasa, Serializable {
    
    private LocalTime vremePocetka;
    private LocalTime vremeZavrsetka;

    public TerminOtkupa() {
    }

    public TerminOtkupa(LocalTime vremePocetka, LocalTime vremeZavrsetka) {
        this.vremePocetka = vremePocetka;
        this.vremeZavrsetka = vremeZavrsetka;
    }

    public LocalTime getVremePocetka() {
        return vremePocetka;
    }

    public LocalTime getVremeZavrsetka() {
        return vremeZavrsetka;
    }

    public void setVremePocetka(LocalTime vremePocetka) {
        this.vremePocetka = vremePocetka;
    }

    public void setVremeZavrsetka(LocalTime vremeZavrsetka) {
        this.vremeZavrsetka = vremeZavrsetka;
    }

    @Override
    public String toString() {
        return vremePocetka.toString() + "-" + vremeZavrsetka.toString();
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
        final TerminOtkupa other = (TerminOtkupa) obj;
        if (!Objects.equals(this.vremePocetka, other.vremePocetka)) {
            return false;
        }
        return Objects.equals(this.vremeZavrsetka, other.vremeZavrsetka);
    }

    @Override
    public String vratiImeKlase() {
        return "TerminOtkupa";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "'" + Time.valueOf(vremePocetka) + "', '" + Time.valueOf(vremeZavrsetka) + "'";
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "vremePocetka='" + Time.valueOf(vremePocetka) + 
               "', vremeZavrsetka='" + Time.valueOf(vremeZavrsetka) + "'";
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "vremePocetka = " + Time.valueOf(vremePocetka) + " AND vremeZavrsetka = " + Time.valueOf(vremeZavrsetka);
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        return "WHERE 1=1";
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            vremePocetka = rs.getTime("vremePocetka").toLocalTime();
            vremeZavrsetka = rs.getTime("vremeZavrsetka").toLocalTime();
            return true;
        } catch (SQLException ex) {
            System.out.println("Greska pri punjenju TerminOtkupa: " + ex.getMessage());
            return false;
        }
    }

}
