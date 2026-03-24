package komunikacija;

import java.io.Serializable;

/**
 *
 * @author igor
 */
public class Odgovor implements Serializable {
    
    private Object rezultat;
    private String greska;

    public Odgovor() {
    }

    public Odgovor(Object rezultat, String greska) {
        this.rezultat = rezultat;
        this.greska = greska;
    }

    public String getGreska() {
        return greska;
    }

    public Object getRezultat() {
        return rezultat;
    }

    public void setGreska(String greska) {
        this.greska = greska;
    }

    public void setRezultat(Object rezultat) {
        this.rezultat = rezultat;
    }
    
    public boolean uspesan() {
        return greska == null;
    }

}
