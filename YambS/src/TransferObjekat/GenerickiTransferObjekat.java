/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TransferObjekat;

import DomenskiObjekat.GeneralDObject;
import DomenskiObjekat.Igra;
import DomenskiObjekat.Korisnik;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sinisa
 */
public class GenerickiTransferObjekat implements Serializable {

    private static final long serialVersionUID = 6529685098267757690L;//jer je vise puta kreirana ova klasa
    public GeneralDObject gdo;
    public String poruka;
    public boolean signal;
    public String nazivOperacije;
    public int currentRecord = -1;
    //ublic Korisnik korisnik;
    public int brojPoena;

    public int getBrojPoena() {
        return brojPoena;
    }

    public void setBrojPoena(int brojPoena) {
        this.brojPoena = brojPoena;
    }
    public ArrayList<Igra> igre = new ArrayList<Igra>();

    public ArrayList<Igra> getIgre() {
        return igre;
    }

    public void setIgre(ArrayList<Igra> igre) {
        this.igre = igre;
    }

   /* public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }*/

    public void setDK(GeneralDObject gdo) {
        this.gdo = gdo;
    }

    public String getPoruka() {
        return poruka;
    }

    public boolean getSignal() {
        return signal;
    }

    public GeneralDObject getDK() {
        return gdo;
    }

    public void setNazivOperacije(String nazivOperacije) {
        this.nazivOperacije = nazivOperacije;
    }

    public void setSignal(boolean signal) {
        this.signal = signal;
    }

    public void setGdo(GeneralDObject gdo) {
        this.gdo = gdo;
    }

    public void setPoruka(String poruka) {
        this.poruka = poruka;
    }

}
