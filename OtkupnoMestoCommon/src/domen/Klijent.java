package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author igor
 */
public class Klijent implements OpstaDomenskaKlasa, Serializable {
    
    private int idKlijent;
    private String ime;
    private String prezime;
    private String brojRacuna;
    private String mejl;
    private String telefon;
    private Mesto mesto;

    public Klijent() {
    }

    public Klijent(int idKlijent, String ime, String prezime, String brojRacuna, String mejl, String telefon, Mesto mesto) {
        this.idKlijent = idKlijent;
        this.ime = ime;
        this.prezime = prezime;
        this.brojRacuna = brojRacuna;
        this.mejl = mejl;
        this.telefon = telefon;
        this.mesto = mesto;
    }

    public int getIdKlijent() {
        return idKlijent;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public String getBrojRacuna() {
        return brojRacuna;
    }

    public String getMejl() {
        return mejl;
    }

    public String getTelefon() {
        return telefon;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setIdKlijent(int idKlijent) {
        this.idKlijent = idKlijent;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public void setBrojRacuna(String brojRacuna) {
        this.brojRacuna = brojRacuna;
    }

    public void setMejl(String mejl) {
        this.mejl = mejl;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }
    
    @Override
    public String toString() {
        return ime + " " + prezime;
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
        final Klijent other = (Klijent) obj;
        return this.idKlijent == other.idKlijent;
    }

    @Override
    public String vratiImeKlase() {
        return "Klijent";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "NULL, '" + ime + "', '" + prezime + "', '" + brojRacuna + 
           "', '" + mejl + "', '" + telefon + "', " + mesto.getIdMesto();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "ime='" + ime + "'" +
           ", prezime='" + prezime + "'" +
           ", brojRacuna='" + brojRacuna + "'" +
           ", mejl='" + mejl + "'" +
           ", telefon='" + telefon + "'" +
           ", idMesto=" + mesto.getIdMesto();
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idKlijent = " + idKlijent;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
         String uslov = "JOIN Mesto ON Klijent.idMesto = Mesto.idMesto WHERE ";
        uslov += (mesto != null && mesto.getIdMesto() > 0) ? "Klijent.idMesto = " + mesto.getIdMesto() : "1=1";
        uslov += (ime != null && !ime.isEmpty()) ? " AND (LOWER(Klijent.ime) LIKE LOWER('%" + ime + "%') OR LOWER(Klijent.prezime) LIKE LOWER('%" + ime + "%'))" : "";
        return uslov;
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            idKlijent = rs.getInt("idKlijent");
            ime = rs.getString("ime");
            prezime = rs.getString("prezime");
            brojRacuna = rs.getString("brojRacuna");
            mejl = rs.getString("mejl");
            telefon = rs.getString("telefon");
            mesto = new Mesto(rs.getInt("idMesto"), rs.getString("nazivMesta"));
            return true;
            
        } catch (SQLException ex) {
            return false;
        }
    }

}
