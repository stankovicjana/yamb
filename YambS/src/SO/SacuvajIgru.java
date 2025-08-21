/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SO;

import DomenskiObjekat.Igra;
import DomenskiObjekat.Korisnik;
import TransferObjekat.GenerickiTransferObjekat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author stank
 */
public class SacuvajIgru extends OpsteIzvrsenjeSO {

    GenerickiTransferObjekat gto;

    public void sacuvajIgru(GenerickiTransferObjekat gto) {
        this.gto = gto;
        opsteIzvrsenjeSO();
    }

    @Override
    public GenerickiTransferObjekat izvrsiSO() {
        try {
            /* Igra novaIgra = new Igra();
      
            novaIgra.setDomacinId(gto.korisnik.idKorisnik);
            novaIgra.setPoeniDomacin(0);
            novaIgra.setPoeniGost(0);

            novaIgra.setStatus(Igra.StatusIgre.CREATED);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            novaIgra.setCreatedAt(LocalDateTime.now().format(formatter));
            novaIgra.setUpdatedAt(LocalDateTime.now().format(formatter));
            // 1. Ubacivanje nove partije
            boolean partijaInsertovana = bbp.insertRecord(novaIgra);

            if (!partijaInsertovana) {
                gto.setSignal(false);
                return gto;
            }
            gto.setSignal(true);
            return gto;*/
            boolean s = bbp.updateRecord((Korisnik)gto.gdo);
            gto.setSignal(s);
            return gto;
        } catch (Exception e) {
            e.printStackTrace();
            gto.setSignal(false);
            gto.setPoruka("Izuzetak prilikom kreiranja partije: " + e.getMessage());
            return gto;
        }

    }

}
