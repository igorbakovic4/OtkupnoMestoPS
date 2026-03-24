package forma.kontroler;

import domen.Zaposleni;
import forma.FrmKonfiguracija;
import forma.FrmServer;
import forma.tablemodel.TableModelZaposleni;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import konfiguracija.Konfiguracija;
import server.Server;

/**
 *
 * @author igor
 */
public class KontrolerForme {
    private final FrmServer frmServer;
    private Server server;
    private Thread serverskaNit;
    private List<Zaposleni> korisnici;
    
    public KontrolerForme(FrmServer forma) {
        this.frmServer = forma;
        pripremiFormu();
    }

    private void pripremiFormu() {
        frmServer.getBtnZaustaviServer().setEnabled(false);
        frmServer.getBtnPokreniServer().setEnabled(true);
        frmServer.getLblStatusServera().setText("Server nije pokrenut.");
        frmServer.getLblStatusServera().setForeground(Color.RED);
        
        korisnici = new ArrayList<>();
        osveziTabelu();
        
        frmServer.setLocationRelativeTo(null);
        frmServer.setVisible(true);
    }
    
    public void pokreniServer() {
        server = new Server(this);
        serverskaNit = new Thread(server);
        serverskaNit.start();
        
        frmServer.getBtnPokreniServer().setEnabled(false);
        frmServer.getBtnZaustaviServer().setEnabled(true);
        frmServer.getLblStatusServera().setText("Server je pokrenut...");
        frmServer.getLblStatusServera().setForeground(new Color(0,100,0));
    }
    
    public void zaustaviServer() {
        if (server != null) {
            server.stopServer();
        }
        
        pripremiFormu();
    }
    
    public void otvoriFormuKonfiguracija() {
        if (server != null && server.isAlive()) {
            int odg = JOptionPane.showConfirmDialog(frmServer,
                "Server je pokrenut. Izmene ce biti primenjene tek pri sledecem pokretanju.\nNastaviti?",
                "Upozorenje", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (odg != JOptionPane.YES_OPTION) return;
        }

        FrmKonfiguracija frmKonf = new FrmKonfiguracija(frmServer, true);
        frmKonf.napuniPolja();
        frmKonf.setLocationRelativeTo(frmServer);

        frmKonf.getBtnSacuvaj().addActionListener(e -> sacuvajKonfiguraciju(frmKonf));

        frmKonf.setVisible(true);
    }
    
    public void ubaciKorisnika(Zaposleni korisnik) {
        korisnici.add(korisnik);
        osveziTabelu();
    }
    
    public void izbaciKorisnika(Zaposleni korisnik) {
        korisnici.remove(korisnik);
        osveziTabelu();
    }
    
    private void osveziTabelu() {
        frmServer.getTblKorisnici().setModel(new TableModelZaposleni(korisnici));
    }
    
    private void sacuvajKonfiguraciju(FrmKonfiguracija frmKonf) {
        String host    = frmKonf.getTxtHostValue();
        String portStr = frmKonf.getTxtPortValue();
        String naziv   = frmKonf.getTxtNazivBazeValue();
        String user    = frmKonf.getTxtUserValue();
        String pass    = frmKonf.getTxtPasswordValue();
        String serverPortStr = frmKonf.getTxtServerPortValue();

        if (host.isEmpty() || portStr.isEmpty() || naziv.isEmpty() || user.isEmpty()) {
            JOptionPane.showMessageDialog(frmKonf,
                "Nijedno polje ne sme biti prazno.",
                "Greska", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int port;
        try {
            port = Integer.parseInt(portStr);
            if (port < 1 || port > 65535) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frmKonf,
                "Port mora biti broj izmedju 1 i 65535.",
                "Greska", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int serverPort;
        try {
            serverPort = Integer.parseInt(serverPortStr);
            if (serverPort < 1 || serverPort > 65535) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frmKonf,
                "Server port mora biti broj izmedju 1 i 65535.",
                "Greska", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Konfiguracija k = Konfiguracija.getInstance();
        k.getProps().setProperty("db.host",     host);
        k.getProps().setProperty("db.port",     String.valueOf(port));
        k.getProps().setProperty("db.name",     naziv);
        k.getProps().setProperty("db.user",     user);
        k.getProps().setProperty("db.password", pass);
        k.getProps().setProperty("server.port", String.valueOf(serverPort));
        k.sacuvaj();

        frmKonf.dispose();
    }
    
    public boolean ulogovan(Zaposleni korisnik) {
        return korisnici.contains(korisnik);
    }
}
