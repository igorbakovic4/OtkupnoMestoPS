package komunikacija;

import java.io.Serializable;

/**
 *
 * @author igor
 */
public class Zahtev implements Serializable{
    
    private Object podatak;
    private Operacija operacija;

    public Zahtev(Object podaci, Operacija operacija) {
        this.podatak = podaci;
        this.operacija = operacija;
    }

    public Zahtev() {
    }

    public Operacija getOperacija() {
        return operacija;
    }

    public Object getPodatak() {
        return podatak;
    }

    public void setOperacija(Operacija operacija) {
        this.operacija = operacija;
    }

    public void setPodatak(Object podaci) {
        this.podatak = podaci;
    }

}
