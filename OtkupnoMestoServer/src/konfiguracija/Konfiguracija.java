package konfiguracija;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;


/**
 *
 * @author igor
 */
public class Konfiguracija {
    
    private static Konfiguracija instance;
    private final Properties props = new Properties();
    private File izvor;

    private Konfiguracija() {
        izvor = new File("db.properties");
        if (izvor.exists()) {
            try (InputStream is = new FileInputStream(izvor)) {
                props.load(is);
                return;
            } catch (IOException ex) {
                throw new RuntimeException("Greska pri ucitavanju db.properties: " + ex.getMessage(), ex);
            }
        }
        
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (is == null)
                throw new RuntimeException("db.properties nije pronadjen.");
            props.load(is);
            izvor = null;
        } catch (IOException ex) {
            throw new RuntimeException("Greska pri ucitavanju konfiguracije: " + ex.getMessage(), ex);
        }
    }

    public static Konfiguracija getInstance() {
        if (instance == null)
            instance = new Konfiguracija();
        return instance;
    }

    public String getHost()     { return props.getProperty("db.host"); }
    public int    getPort()     { return Integer.parseInt(props.getProperty("db.port")); }
    public String getNazivBaze(){ return props.getProperty("db.name"); }
    public String getUser()     { return props.getProperty("db.user"); }
    public String getPassword() { return props.getProperty("db.password"); }
    public int getServerPort() {
        return Integer.parseInt(props.getProperty("server.port", "2209"));
    }
    public Properties getProps() { return props; }

    public String getUrl() {
        return String.format(
            "jdbc:mysql://%s:%d/%s",
            getHost(),
            getPort(),
            getNazivBaze()
        );
    }
    
    public void sacuvaj() {
        File odrediste = (izvor != null) ? izvor : new File("db.properties");
        try (OutputStream os = new FileOutputStream(odrediste)) {
            props.store(os, "OtkupnoMesto — konfiguracija baze podataka");
        } catch (IOException ex) {
            throw new RuntimeException("Nije moguce sacuvati konfiguraciju: " + ex.getMessage(), ex);
        }
    }
}
