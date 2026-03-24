package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author igor
 */
public class Mesto implements OpstaDomenskaKlasa, Serializable {

    private int idMesto;
    private String nazivMesta;

    public Mesto() {
    }

    public Mesto(int idMesto, String nazivMesta) {
        this.idMesto = idMesto;
        this.nazivMesta = nazivMesta;
    }

    public int getIdMesto() {
        return idMesto;
    }

    public String getNazivMesta() {
        return nazivMesta;
    }

    public void setIdMesto(int idMesto) {
        this.idMesto = idMesto;
    }

    public void setNazivMesta(String nazivMesta) {
        this.nazivMesta = nazivMesta;
    }

    @Override
    public String toString() {
        return nazivMesta;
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
        final Mesto other = (Mesto) obj;
        return this.idMesto == other.idMesto;
    }

    @Override
    public String vratiImeKlase() {
        return "Mesto";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return "NULL, '" + nazivMesta + "'";
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "nazivMesta='" + nazivMesta + "'";
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idMesto = " + idMesto;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
        return "WHERE 1=1";
    }

    @Override
    public boolean napuni(ResultSet rs) {
        try {
            idMesto = rs.getInt("idMesto");
            nazivMesta = rs.getString("nazivMesta");
            return true;
        } catch (SQLException ex) {
        }
        return false;
    }

    
}
