package tablemodel;

import domen.StavkaEvidencije;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author igor
 */
public class TableModelStavke extends AbstractTableModel {

    private List<StavkaEvidencije> stavke;
    private String[] naziviKolona = {"Proizvod","Bruto","Neto","Tara","Cena","Ukupno"};
    
    public TableModelStavke(List<StavkaEvidencije> stavke) {
        this.stavke = stavke;
    }
    
    @Override
    public int getRowCount() {
        return stavke.size();
    }

    @Override
    public int getColumnCount() {
        return naziviKolona.length;
    }

    @Override
    public Object getValueAt(int row, int column) {
        StavkaEvidencije se = stavke.get(row);
        
        switch (column) {
            case 0:
                return se.getProizvod().getNazivProizvoda();
            case 1:
                return se.getKolicinaBruto();
            case 2:
                return se.getKolicinaNeto();
            case 3:
                return se.getKolicinaTara();
            case 4:
                return se.getJedinicnaCena();
            case 5:
                return se.getCenaStavke();
            default:
                return "ERROR";
        }
    }

    @Override
    public String getColumnName(int column) {
        return naziviKolona[column];
    }
    
}
