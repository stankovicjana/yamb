package Server;

import DomenskiObjekat.Korisnik;

/*
 * KontrolerServer.java
 *
 * 12.03.2019
 *
 * @autor  prof. dr Sinisa Vlajic
 *
 * Katedra za softversko inzenjerstvo
 *
 * Laboratorija za softversko inzenjerstvo
 *
 * Fakultet organizacionih nauka - Beograd
 *
 */

class KontrolerServerKorisnik 
{
   public static void main(String arg[]) throws Exception
    { 
      GenerickiKontrolerServer gks = new GenerickiKontrolerServer(new Korisnik()); 
      gks.izvrsiGenerickiKontroler();
    }

  }