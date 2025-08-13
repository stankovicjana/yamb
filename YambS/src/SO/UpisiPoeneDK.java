/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SO;

import DomenskiObjekat.Korisnik;
import DomenskiObjekat.Partija;
import TransferObjekat.GenerickiTransferObjekat;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author nodas
 */
public class UpisiPoeneDK extends OpsteIzvrsenjeSO {

    GenerickiTransferObjekat gto;

    public void upisiPoene(GenerickiTransferObjekat gto) {
        this.gto = gto;
        opsteIzvrsenjeSO();
    }

    @Override
    public GenerickiTransferObjekat izvrsiSO() {

        /* Korisnik korisnik = (Korisnik) gto.getDK();
//            String whereUslov = " WHERE korisnickoIme like '" + korisnik.getKorisnickoIme() + "' AND sifra like '" + korisnik.getSifra()+"' ";
        boolean s = bbp.updateRecord(gto.getDK());
        gto.setSignal(s);
        return s;*/
        try {
            // Pretpostavljamo da je u gto već setovan objekat tipa Partija
            Partija novaPartija = (Partija) gto.getDK();

            // 1. Ubacivanje nove partije
            boolean partijaInsertovana = bbp.insertRecord(novaPartija);

            if (!partijaInsertovana) {
                gto.setSignal(false);
                return gto;
            }

            gto.setSignal(true);
            gto.setPoruka("Uspešno upisana partija i povezani korisnici.");
            return gto;
        } catch (Exception e) {
            e.printStackTrace();
            gto.setSignal(false);
            gto.setPoruka("Greška prilikom upisa partije: " + e.getMessage());
            return gto;
        }
    }

   


}
