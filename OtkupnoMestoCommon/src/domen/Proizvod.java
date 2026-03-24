package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author igor
 */
public class Proizvod implements OpstaDomenskaKlasa, Serializable {
    
    private int idProizvod;
    private String nazivProizvoda;
    private double cena;

    public Proizvod() {
    }

    public Proizvod(int idProizvod, String nazivProizvoda, double cena) {
        this.idProizvod = idProizvod;
        this.nazivProizvoda = nazivProizvoda;
        this.cena = cena;
    }

    public int getIdProizvod() {
        return idProizvod;
    }

    public String getNazivProizvoda() {
        return nazivProizvoda;
    }

    public double getCena() {
        return cena;
    }

    public void setIdProizvod(int idProizvod) {
        this.idProizvod = idProizvod;
    }

    public void setNazivProizvoda(String nazivProizvoda) {
        this.nazivProizvoda = nazivProizvoda;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return nazivProizvoda;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Proizvod other = (Proizvod) obj;
        return this.idProizvod == other.idProizvod;
    }

    @Override
    public String vratiImeKlase() {
        return "Proizvod";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "NULL, '" + nazivProizvoda + "', " + cena;
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "nazivProizvoda='" + nazivProizvoda + "', cena=" + cena;
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idProizvod = " + idProizvod;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        return "WHERE 1=1";
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            idProizvod = rs.getInt("idProizvod");
            nazivProizvoda = rs.getString("nazivProizvoda");
            cena = rs.getDouble("cena");
            
            return true;
        } catch (SQLException ex) {
            return false;
        }
    }

   
    
    
    
}
