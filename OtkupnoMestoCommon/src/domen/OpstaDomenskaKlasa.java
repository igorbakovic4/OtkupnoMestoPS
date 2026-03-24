package domen;

import java.sql.ResultSet;

/**
 *
 * @author igor
 */
public interface OpstaDomenskaKlasa {
    
    String vratiImeKlase();
    String vratiVrednostiAtributa();
    String postaviVrednostiAtributa();
    String vratiUslovZaNadjiSlog();
    String vratiUslovZaNadjiSlogove();
    boolean napuni(ResultSet rs);
}
