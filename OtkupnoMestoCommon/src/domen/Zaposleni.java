package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author igor
 */
public class Zaposleni implements OpstaDomenskaKlasa, Serializable {
    
    private int idZaposleni;
    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String lozinka;
    private double satnica;
    private String mejl;
    private String telefon;

    public Zaposleni() {
    }

    public Zaposleni(int idZaposleni, String ime, String prezime, String korisnickoIme, String lozinka, double satnica, String mejl, String telefon) {
        this.idZaposleni = idZaposleni;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
        this.satnica = satnica;
        this.mejl = mejl;
        this.telefon = telefon;
    }
    
    public Zaposleni(String korisnickoIme, String lozinka) {
        this.korisnickoIme = korisnickoIme;
        this.lozinka = lozinka;
    }

    public int getIdZaposleni() {
        return idZaposleni;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public String getLozinka() {
        return lozinka;
    }

    public double getSatnica() {
        return satnica;
    }

    public String getMejl() {
        return mejl;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setIdZaposleni(int idZaposleni) {
        this.idZaposleni = idZaposleni;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public void setSatnica(double satnica) {
        this.satnica = satnica;
    }

    public void setMejl(String mejl) {
        this.mejl = mejl;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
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
        final Zaposleni other = (Zaposleni) obj;
        return this.idZaposleni == other.idZaposleni;
    }

    @Override
    public String vratiImeKlase() {
        return "Zaposleni";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "NULL, '" + ime + "', '" + prezime + "', '" + korisnickoIme + 
           "', '" + lozinka + "', " + satnica + ", '" + mejl + "', '" + telefon + "'";

    }

    @Override
    public String postaviVrednostiAtributa() {
        return "ime='" + ime + "'" +
           ", prezime='" + prezime + "'" +
           ", korisnickoIme='" + korisnickoIme + "'" +
           ", sifra='" + lozinka + "'" +
           ", satnica=" + satnica +
           ", mejl='" + mejl + "'" +
           ", telefon='" + telefon + "'";
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idZaposleni = " + idZaposleni;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        return "WHERE 1=1";
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            this.idZaposleni = rs.getInt("idZaposleni");
            this.ime = rs.getString("ime");
            this.prezime = rs.getString("prezime");
            this.korisnickoIme = rs.getString("korisnickoIme");
            this.lozinka = rs.getString("sifra");
            this.satnica = rs.getDouble("satnica");
            this.mejl = rs.getString("mejl");
            this.telefon = rs.getString("telefon");

            return true;
        } catch (SQLException ex) {
            System.out.println("Objekat ne može da se napuni: " + ex.getMessage());
        }
        return false;
    }

    
    
    
}
