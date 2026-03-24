package forma.tablemodel;

import domen.Zaposleni;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author igor
 */
public class TableModelZaposleni extends AbstractTableModel {

    private List<Zaposleni> zaposleni;
    private String[] naziviKolona = {"ID","Ime","Prezime","Korisnicko ime"};
    
    public TableModelZaposleni(List<Zaposleni> zaposleni) {
        this.zaposleni = zaposleni;
    }
    
    @Override
    public int getRowCount() {
        return zaposleni.size();
    }

    @Override
    public int getColumnCount() {
        return naziviKolona.length;
    }

    @Override
    public Object getValueAt(int row, int column) {
        Zaposleni z = zaposleni.get(row);
        switch(column) {
            case 0: return z.getIdZaposleni();
            case 1: return z.getIme();
            case 2: return z.getPrezime();
            case 3: return z.getKorisnickoIme();
            default: return "ERROR";
        }
    }

    @Override
    public String getColumnName(int column) {
        return naziviKolona[column];
    }
    
    
    
}
