package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

/**
 *
 * @author igor
 */
public class StavkaEvidencije implements OpstaDomenskaKlasa, Serializable {
    
    private int idEvidencijaOtkupa;
    private int rb;
    private double kolicinaBruto;
    private double kolicinaTara;
    private double kolicinaNeto;
    private double jedinicnaCena;
    private double cenaStavke;
    private Proizvod proizvod;

    public StavkaEvidencije() {
    }

    public StavkaEvidencije(int idEvidencijaOtkupa, int rb, double kolicinaBruto, double kolicinaTara, double kolicinaNeto, double jedinicnaCena, double cenaStavke, Proizvod proizvod) {
        this.idEvidencijaOtkupa = idEvidencijaOtkupa;
        this.rb = rb;
        this.kolicinaBruto = kolicinaBruto;
        this.kolicinaTara = kolicinaTara;
        this.kolicinaNeto = kolicinaNeto;
        this.jedinicnaCena = jedinicnaCena;
        this.cenaStavke = cenaStavke;
        this.proizvod = proizvod;
    }

    public int getIdEvidencijaOtkupa() {
        return idEvidencijaOtkupa;
    }

    public int getRb() {
        return rb;
    }

    public double getKolicinaBruto() {
        return kolicinaBruto;
    }

    public double getKolicinaTara() {
        return kolicinaTara;
    }

    public double getKolicinaNeto() {
        return kolicinaNeto;
    }

    public double getJedinicnaCena() {
        return jedinicnaCena;
    }

    public double getCenaStavke() {
        return cenaStavke;
    }

    public Proizvod getProizvod() {
        return proizvod;
    }

    public void setIdEvidencijaOtkupa(int idEvidencijaOtkupa) {
        this.idEvidencijaOtkupa = idEvidencijaOtkupa;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final StavkaEvidencije other = (StavkaEvidencije) obj;
        if (this.rb != other.rb) {
            return false;
        }
        return Objects.equals(this.idEvidencijaOtkupa, other.idEvidencijaOtkupa);
    }

    @Override
    public String vratiImeKlase() {
        return "StavkaEvidencije";
    }

    @Override
    public String vratiVrednostiAtributa() {
        return idEvidencijaOtkupa + ", " + rb + ", " + 
               kolicinaBruto + ", " + kolicinaTara + ", " + kolicinaNeto + ", " + 
               jedinicnaCena + ", " + cenaStavke + ", " + proizvod.getIdProizvod();
    }

    @Override
    public String postaviVrednostiAtributa() {
        return "kolicinaBruto=" + kolicinaBruto +
               ", kolicinaTara=" + kolicinaTara +
               ", kolicinaNeto=" + kolicinaNeto +
               ", jedinicnaCena=" + jedinicnaCena +
               ", cenaStavke=" + cenaStavke +
               ", idProizvod=" + proizvod.getIdProizvod();
    }

    @Override
    public String vratiUslovZaNadjiSlog() {
        return "idEvidencijaOtkupa = " + idEvidencijaOtkupa;
    }

    @Override
    public String vratiUslovZaNadjiSlogove() {
         return "JOIN Proizvod ON StavkaEvidencije.idProizvod = Proizvod.idProizvod " +
           "WHERE idEvidencijaOtkupa = " + idEvidencijaOtkupa;
    }

    @Override
    public boolean napuni(ResultSet rs) {
         try {
            idEvidencijaOtkupa = rs.getInt(1);
            rb = rs.getInt(2);
            kolicinaBruto = rs.getDouble(3);
            kolicinaTara = rs.getDouble(4);
            kolicinaNeto = rs.getDouble(5);
            jedinicnaCena = rs.getDouble(6);
            cenaStavke = rs.getDouble(7);
            proizvod = new Proizvod(rs.getInt(8), rs.getString(10), rs.getDouble(11));
            return true;
        } catch(SQLException ex) {
            System.out.println("Greska pri punjenju.");
            return false;
        }
    }

   
    
}
