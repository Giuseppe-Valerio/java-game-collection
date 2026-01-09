package it.epicode.classi;

import it.epicode.exception.GiocatoreNonValidoException;

public class GiochiDaTavolo  extends Gioco{
    private int numeroGiocatori;
    private int durataPartita;

    public GiochiDaTavolo(int idGioco, String titolo, int annoPubblicazione, double prezzo, int numeroGiocatori, int durataPartita) throws GiocatoreNonValidoException {
        super(idGioco, titolo, annoPubblicazione, prezzo);
        if(numeroGiocatori < 2 || numeroGiocatori > 10){
            throw new GiocatoreNonValidoException("Il numero di giocatori deve essere con un minimo di due persone ed un massimo di 10 persone!!!");
        }
        this.numeroGiocatori = numeroGiocatori;
        this.durataPartita = durataPartita;
    }

    public int getNumeroGiocatori() {
        return numeroGiocatori;
    }

    public void setNumeroGiocatori(int numeroGiocatori) throws GiocatoreNonValidoException {
        if(numeroGiocatori < 2 || numeroGiocatori > 10){
            throw new GiocatoreNonValidoException("Il numero di giocatori deve essere con un minimo di due persone ed un massimo di 10 persone!!!");
        }
        this.numeroGiocatori = numeroGiocatori;
    }

    public int getDurataPartita() {
        return durataPartita;
    }

    public void setDurataPartita(int durataPartita) {
        this.durataPartita = durataPartita;
    }

    @Override
    public String toString() {
        return "GiochiDaTavolo{" +
                "numeroGiocatori=" + numeroGiocatori +
                ", durataPartita=" + durataPartita +
                '}';
    }
}
