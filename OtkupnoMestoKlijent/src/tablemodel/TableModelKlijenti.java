package tablemodel;

import domen.Klijent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author igor
 */
public class TableModelKlijenti extends AbstractTableModel {

    private final List<Klijent> klijenti;
    private final String[] naziviKolona = {"Ime", "Prezime", "Broj računa", "Mejl", "Telefon", "Mesto"};
    
    public TableModelKlijenti(List<Klijent> klijenti) {
        this.klijenti = (klijenti != null) ? klijenti : new ArrayList<>();
    }
    
    @Override
    public int getRowCount() {
        return klijenti.size();
    }

    @Override
    public int getColumnCount() {
        return naziviKolona.length;
    }

    @Override
    public Object getValueAt(int row, int column) {
        Klijent k = klijenti.get(row);
        
        switch(column) {
            case 0: return k.getIme();
            case 1: return k.getPrezime();
            case 2: return k.getBrojRacuna();
            case 3: return k.getMejl();
            case 4: return k.getTelefon();
            case 5: return k.getMesto().getNazivMesta();
            default: return "ERROR";
        }
    }

    @Override
    public String getColumnName(int column) {
        return naziviKolona[column];
    }
    
    
}
