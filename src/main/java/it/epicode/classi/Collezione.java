package it.epicode.classi;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Collezione {

    private List<Gioco> giochi = new ArrayList<>();

    // Aggiunta gioco (no duplicati)
    public void aggiungiGioco(Gioco g) {
        boolean esiste = giochi.stream()
                .anyMatch(gioco -> gioco.getIdGioco() == g.getIdGioco());

        if (esiste) {
            System.out.println("Gioco già presente nella lista");
            return;
        }

        giochi.add(g);
        System.out.println("Gioco aggiunto con successo");
    }

    // Ricerca per ID
    public Gioco ricercaPerId(int id) {
        return giochi.stream()
                .filter(g -> g.getIdGioco() == id)
                .findFirst()
                .orElse(null);
    }

    // Ricerca per prezzo
    public List<Gioco> ricercaPerPrezzo(double prezzo) {
        List<Gioco> risultati = giochi.stream()
                .filter(g -> g.getPrezzo() <= prezzo)
                .collect(Collectors.toList());

        if (risultati.isEmpty()) {
            System.out.println("Non ci sono giochi con un prezzo più basso di: " + prezzo);
        } else {
            System.out.println("I giochi con un prezzo uguale o più basso di: " + prezzo + " sono:");
        }

        return risultati;
    }

    // Ricerca per numero giocatori (giochi da tavolo)
    public List<GiochiDaTavolo> ricercaPerNumeroGiocatori(int numGiocatori) {
        List<GiochiDaTavolo> risultati = giochi.stream()
                .filter(g -> g instanceof GiochiDaTavolo)
                .map(g -> (GiochiDaTavolo) g)
                .filter(gt -> gt.getNumeroGiocatori() == numGiocatori)
                .collect(Collectors.toList());

        if (risultati.isEmpty()) {
            System.out.println("Nessun gioco da tavolo con " + numGiocatori + " giocatori.");
        } else {
            System.out.println("Giochi da tavolo con " + numGiocatori + " giocatori:");
        }

        return risultati;
    }

    // Rimozione per ID
    public boolean rimozionePerId(int id) {
        boolean rimosso = giochi.removeIf(g -> g.getIdGioco() == id);

        if (rimosso) {
            System.out.println("Gioco con ID: " + id + " rimosso");
        } else {
            System.out.println("Gioco con ID: " + id + " non trovato");
        }

        return rimosso;
    }

    // Aggiornamento gioco
    public boolean aggiornaGioco(int id, String nuovoTitolo, int nuovoAnno, double nuovoPrezzo) {
        Gioco gioco = ricercaPerId(id);

        if (gioco == null) {
            System.out.println("Gioco con ID " + id + " non trovato.");
            return false;
        }

        gioco.setTitolo(nuovoTitolo);
        gioco.setAnnoPubblicazione(nuovoAnno);
        gioco.setPrezzo(nuovoPrezzo);

        System.out.println("Gioco con ID: " + id + " aggiornato");
        return true;
    }

    // Lista giochi
    public List<Gioco> listaGiochi() {
        return new ArrayList<>(giochi);
    }

    // Gioco con prezzo più alto
    public Gioco giocoConPrezzoPiuAlto() {
        return giochi.stream()
                .max(Comparator.comparingDouble(Gioco::getPrezzo))
                .orElse(null);
    }

    // Media prezzi
    public double mediaPrezziGiochi() {
        return giochi.stream()
                .mapToDouble(Gioco::getPrezzo)
                .average()
                .orElse(0);
    }
}
