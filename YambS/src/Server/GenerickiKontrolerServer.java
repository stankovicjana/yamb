package Server;

import DomenskiObjekat.GeneralDObject;
import DomenskiObjekat.Korisnik;
import SO.AzurirajDK;
import SO.ObrisiDK;
import SO.OsveziListu;
import SO.PridruziSe;
import SO.PrijavaDK;
import SO.SacuvajIgru;
import SO.UpisiPoeneDK;
import SO.ZapocniIgru;
import SO.ZavrsiPotez;
import TransferObjekat.GenerickiTransferObjekat;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author user*
 */
public class GenerickiKontrolerServer {

    static ServerSocket ss;
    static List<Klijent> lkl = new ArrayList<>();

    //static List<Klijent> lkl = new ArrayList<>();
    public static List<Korisnik> ulogovaniKlijenti = new ArrayList<>();
    GeneralDObject gdo;
    static int brojKlijenta;
    private static final int PORT = 8189;

    public GenerickiKontrolerServer() {
    }

    public GenerickiKontrolerServer(GeneralDObject gdo) {
        this.gdo = gdo;
    }

    void izvrsiGenerickiKontroler() throws Exception {
        ss = new ServerSocket(8189);
        System.out.println("Podignut je serverski program:");
        while (true) {
            Socket soketS = ss.accept();
            Klijent kl = new Klijent(soketS, ++brojKlijenta);
            lkl.add(kl);
        }

    }

    class Klijent extends Thread {

        public Klijent(Socket soketS1, int brojKlijenta) {
            soketS = soketS1;
            this.brojKlijenta = brojKlijenta;

            System.out.println("Klijent:" + brojKlijenta + " je uspostavio konekciju!!!");
            start();
        }

        public void run() {
            try {
                GenerickiTransferObjekat tok;
                out = new ObjectOutputStream(soketS.getOutputStream());
                in = new ObjectInputStream(soketS.getInputStream());

                while (true) {
                    Object obj = in.readObject();
                    System.out.println("Usao je u while i objekat je: " + (obj == null ? "null" : "not null"));
                    if (obj instanceof GenerickiTransferObjekat) {
                        tok = (GenerickiTransferObjekat) obj;
                        switch (tok.nazivOperacije) {
                            case "prijaviKorisnika":
                                prijavaDK(tok);
                                break;
                            case "upisiPoene":
                                upisiPoeneDK(tok);
                                break;
                            case "izmeniKorisnika":
                                izmeniPodatkeDK(tok);
                                break;
                            case "obrisiKorisnika":
                                obrisiDK(tok);
                                break;
                            case "zapocniIgru":
                                igra(tok);
                                break;
                            case "osveziIgre":
                                osveziListu(tok);
                                break;
                            case "pridruziSe":
                                pridruziSe(tok);
                                break;
                            case "sacuvajIgru":
                                sacuvajIgru(tok);
                                break;
                            default:
                                // prosledi poruku protivniku
                                break;
                        }
                        out.reset();
                        out.writeObject(tok);
                        out.flush();
                    }
                }
            } catch (Exception e) {
                System.out.println("Greska u komunikaciji: " + e.getMessage());
            }
        }

        Socket soketS;
        ObjectOutputStream out;
        ObjectInputStream in;
        int brojKlijenta;

        private GenerickiTransferObjekat prijavaDK(GenerickiTransferObjekat gto) {
            new PrijavaDK().prijavaKorisnika(gto);
            return gto;
        }

        private GenerickiTransferObjekat upisiPoeneDK(GenerickiTransferObjekat gto) {
            new UpisiPoeneDK().upisiPoene(gto);
            return gto;
        }

        private GenerickiTransferObjekat izmeniPodatkeDK(GenerickiTransferObjekat gto) {
            new AzurirajDK().azurirajKorisnika(gto);
            return gto;
        }

        private GenerickiTransferObjekat obrisiDK(GenerickiTransferObjekat gto) {
            new ObrisiDK().obrisiKorisnika(gto);
            return gto;
        }

        private GenerickiTransferObjekat igra(GenerickiTransferObjekat gto) {
            new ZapocniIgru().zapocniIgru(gto);
            return gto;
        }

        private GenerickiTransferObjekat osveziListu(GenerickiTransferObjekat gto) {
            new OsveziListu().osveziListu(gto);
            return gto;
        }

        private GenerickiTransferObjekat pridruziSe(GenerickiTransferObjekat gto) {
            new PridruziSe().pridruziSe(gto);
            return gto;
        }

        private GenerickiTransferObjekat sacuvajIgru(GenerickiTransferObjekat gto) {
            new SacuvajIgru().sacuvajIgru(gto);
            return gto;
        }
    }
}
