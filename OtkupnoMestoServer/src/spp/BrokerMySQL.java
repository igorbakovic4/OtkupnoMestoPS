package spp;

import domen.OpstaDomenskaKlasa;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import konfiguracija.Konfiguracija;

/**
 *
 * @author igor
 */
public class BrokerMySQL implements BrokerBazePodataka {

    private static BrokerMySQL instance;
    private Connection konekcija;
    private Statement statement;
    private String poruka = "";

    private BrokerMySQL() {
    }
    
    public static BrokerMySQL getInstance() {
        if(instance == null)
            instance = new BrokerMySQL();
        return instance;
    }
    
    @Override
    public boolean otvoriBazu() {
        try {
            Konfiguracija k = Konfiguracija.getInstance();
            konekcija = DriverManager.getConnection(k.getUrl(), k.getUser(), k.getPassword());
            konekcija.setAutoCommit(false);
            return true;
        } catch (SQLException ex) {
            poruka = "Nije moguće otvoriti bazu: " + ex.getMessage();
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean zatvoriBazu() {
        try {
            konekcija.close();
            return true;
        } catch (SQLException ex) {
            poruka = "Nije moguće zatvoriti bazu: " + ex.getMessage();
            ex.printStackTrace();
        } catch (NullPointerException ex) {
            poruka = "Baza je već zatvorena.";
        }
        return false;
    }

    @Override
    public boolean commitTransakcije() {
        try {
            konekcija.commit();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
        } 
        return false;
    }

    @Override
    public boolean rollbackTransakcije() {
        try {
            konekcija.rollback();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
        } 
        return false;
    }

    @Override
    public int dodajSlog(OpstaDomenskaKlasa odk) {
        String upit;
        try {
            upit = "INSERT INTO " + odk.vratiImeKlase() +
                    " VALUES (" + odk.vratiVrednostiAtributa() + ")";
            PreparedStatement ps = konekcija.prepareStatement(upit, Statement.RETURN_GENERATED_KEYS);
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            
            if(rs.next()) {
                int id = rs.getInt(1);
                rs.close();
                ps.close();
                poruka = "Uspešno zamapćen slog u bazi.";
                return id;
            }
            return 0;
        } catch (SQLException ex) {
            poruka = "Nije uspešno zamapćen slog u bazi: " + ex.getMessage();
            return -1;
        } 
    }

    @Override
    public boolean izmeniSlog(OpstaDomenskaKlasa odk) {
        String upit;
        try {
            statement = konekcija.createStatement();
            upit = "UPDATE " + odk.vratiImeKlase() + 
                    " SET " + odk.postaviVrednostiAtributa() +
                    " WHERE " + odk.vratiUslovZaNadjiSlog();
            statement.executeUpdate(upit);
            statement.close();
        } catch (SQLException ex) {
            poruka = "Nije uspešno promenjen slog u bazi: " + ex.getMessage();
            return false;
        }
        poruka = "Uspešno promenjen slog u bazi.";
        return true;
    }

    @Override
    public boolean obrisiSlog(OpstaDomenskaKlasa odk) {
        String upit;
        try {
            statement = konekcija.createStatement();
            upit = "DELETE FROM " + odk.vratiImeKlase() + " WHERE " + odk.vratiUslovZaNadjiSlog();
            statement.executeUpdate(upit);
            statement.close();
        } catch (SQLException ex) {
            poruka = "Nije uspešno obrisan slog iz baze: " + ex.getMessage();
            return false;
        }
        poruka = "Uspešno obrisan slog iz baze.";
        return true;
    }
    
    @Override
    public OpstaDomenskaKlasa pronadjiSlog(OpstaDomenskaKlasa odk, String uslov) {
        String upit = "SELECT * FROM " + odk.vratiImeKlase() + " " + uslov;
        OpstaDomenskaKlasa slog = null;
        try {
            statement = konekcija.createStatement();
            ResultSet rs = statement.executeQuery(upit);
            
            if(rs.next()) {
                slog = odk.getClass().getDeclaredConstructor().newInstance();
                slog.napuni(rs);
            }
            rs.close();
            statement.close();
            poruka = "Uspešno pronadjen slog u bazi.";
        } catch (Exception ex) {
            poruka = "Nije uspešno pronadjen slog u bazi: " + ex.getMessage();
            return null;
        }
        return slog;
    }

    @Override
    public List<OpstaDomenskaKlasa> pronadjiSlogove(OpstaDomenskaKlasa odk, String uslov) {
        String upit = "SELECT * FROM " + odk.vratiImeKlase() + " " + uslov;
        List<OpstaDomenskaKlasa> lista = new ArrayList<>();
        try {
            statement = konekcija.createStatement();
            ResultSet rs = statement.executeQuery(upit);
            
            while(rs.next()) {
                OpstaDomenskaKlasa slog = odk.getClass().getDeclaredConstructor().newInstance();
                if(slog.napuni(rs))
                    lista.add(slog);
            }
            
            statement.close();
        } catch (Exception ex) {
            poruka = "Nisu uspešno pronadjeni slogovi u bazi: " + ex.getMessage();
            return null;
        }
        poruka = "Uspešno pronadjeni slogovi u bazi.";
        return lista;
    }

    @Override
    public String vratiPorukuMetode() {
        return poruka;
    }

    @Override
    public void isprazniPoruku() {
        poruka = "";
    }
    
    @Override
    public void postaviPorukuMetode(String poruka) {
        this.poruka = poruka;
    }
    
}
