/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SO;

import DomenskiObjekat.GeneralDObject;
import DomenskiObjekat.Igra;
import TransferObjekat.GenerickiTransferObjekat;

/**
 *
 * @author stank
 */
public class OsveziListu extends OpsteIzvrsenjeSO {

    GenerickiTransferObjekat gto;

    public void osveziListu(GenerickiTransferObjekat gto) {
        this.gto = gto;
        opsteIzvrsenjeSO();
    }

    @Override
    public GenerickiTransferObjekat izvrsiSO() {
        
        java.util.ArrayList<GeneralDObject> res = bbp.getAllRecords(new Igra());

        java.util.ArrayList<DomenskiObjekat.Igra> igre = new java.util.ArrayList<>();
        for (GeneralDObject o : res) {
            igre.add((DomenskiObjekat.Igra) o);
        }
       
        gto.setSignal(true);
        gto.setIgre(igre);
        gto.setPoruka("Učitano igara: " + igre.size());
        return gto;
    }
}
