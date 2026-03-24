package tablemodel;

import domen.EvidencijaOtkupa;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author igor
 */
public class TableModelEvidencijeOtkupa extends AbstractTableModel {

    private List<EvidencijaOtkupa> evidencije;
    private String[] naziviKolona = {"Zaposleni", "Klijent", "Datum", "Ukupan iznos"};
    
    public TableModelEvidencijeOtkupa(List<EvidencijaOtkupa> evidencije) {
        this.evidencije = (evidencije != null) ? evidencije : new ArrayList<>();
    }
    
    @Override
    public int getRowCount() {
        return evidencije.size();
    }

    @Override
    public int getColumnCount() {
        return naziviKolona.length;
    }

    @Override
    public Object getValueAt(int row, int column) {
        EvidencijaOtkupa eo = evidencije.get(row);
        switch(column) {
            case 0: return eo.getZaposleni().getIme() + " " + eo.getZaposleni().getPrezime();
            case 1: return eo.getKlijent().getIme() + " " + eo.getKlijent().getPrezime();
            case 2: return eo.getDatum();
            case 3: return eo.getUkupanIznos();
            default: return "ERROR";
        }
    }

    @Override
    public String getColumnName(int column) {
        return naziviKolona[column];
    }
    
    
    
}
