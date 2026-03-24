package forme;

import java.awt.Color;
import java.time.Duration;
import javax.swing.JLabel;

/**
 *
 * @author igor
 */
public class StatusLabela {
    
    private final JLabel labela;
    private Thread tajmer;

    public StatusLabela(JLabel labela) {
        this.labela = labela;
    }
    
    public void prikaziPoruku(String tekst, Color boja, int sekundi) {
        if (tajmer != null && tajmer.isAlive()) {
            tajmer.interrupt();
        }
        
        labela.setText(tekst);
        labela.setForeground(boja);
        
        tajmer = new Thread(() -> {
           try {
               Thread.sleep(sekundi * 1000);
               labela.setText("");
           } catch(InterruptedException ex) {}
        });
        
        tajmer.setDaemon(true);//ne ceka se zavrsetak niti kada se prekine radi programa
        tajmer.start();
    }
    
    public void uspeh(String tekst) {
        prikaziPoruku(tekst, new Color(0, 128, 0), 4);
    }

    public void greska(String tekst) {
        prikaziPoruku(tekst, Color.RED, 4);
    }
    
}
