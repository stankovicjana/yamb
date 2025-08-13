/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SO;

import TransferObjekat.GenerickiTransferObjekat;

/**
 *
 * @author stank
 */
public class ZavrsiPotez extends OpsteIzvrsenjeSO{
    GenerickiTransferObjekat gto;

    public void zavrsiPotez(GenerickiTransferObjekat gto) {
        this.gto = gto;
        opsteIzvrsenjeSO();
    }

    @Override
    public GenerickiTransferObjekat izvrsiSO() {
        gto.setSignal(true);
        gto.setPoruka("Gotovo");
        return gto;
    }
}
