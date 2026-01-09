package it.epicode;

import it.epicode.classi.*;
import it.epicode.exception.GiocatoreNonValidoException;

public class Main {

    public static void main(String[] args) {

        Collezione collezione = new Collezione();

        try {

            GiochiDaTavolo gdt1 = new GiochiDaTavolo(1, "Monopoly", 1935, 29.99, 4, 120);
            GiochiDaTavolo gdt2 = new GiochiDaTavolo(2, "Risiko", 1959, 34.99, 6, 180);
            GiochiDaTavolo gdt3 = new GiochiDaTavolo(3, "Cluedo", 1949, 24.99, 4, 90);

            collezione.aggiungiGioco(gdt1);
            collezione.aggiungiGioco(gdt2);
            collezione.aggiungiGioco(gdt3);


            VideoGioco vg1 = new VideoGioco(4, "Zelda", 2017, 59.99, "Nintendo Switch", 80, Genere.AVVENTURA);
            VideoGioco vg2 = new VideoGioco(5, "FIFA 23", 2023, 69.99, "PlayStation", 100, Genere.SPORT);
            VideoGioco vg3 = new VideoGioco(6, "Final Fantasy", 2020, 64.99, "PC", 120, Genere.FANTASY);

            collezione.aggiungiGioco(vg1);
            collezione.aggiungiGioco(vg2);
            collezione.aggiungiGioco(vg3);

        } catch (GiocatoreNonValidoException e) {
            System.out.println(e.getMessage());
        }


        // LISTA COMPLETA

        System.out.println("\n--- LISTA GIOCHI ---");
        collezione.listaGiochi().forEach(g ->
                System.out.println("- " + g.getTitolo() + " (" + g.getClass().getSimpleName() + ")")
        );


        // RICERCA PER ID

        System.out.println("\n--- RICERCA PER ID (2) ---");
        Gioco trovato = collezione.ricercaPerId(2);
        if (trovato != null) {
            System.out.println("Trovato: " + trovato.getTitolo() + " (" + trovato.getClass().getSimpleName() + ")");
        }


        // RICERCA PER PREZZO

        System.out.println("\n--- RICERCA PER PREZZO <= 40 ---");
        collezione.ricercaPerPrezzo(40).forEach(g ->
                System.out.println(g.getTitolo() + " - " + g.getPrezzo() + "€")
        );


        // RICERCA PER NUMERO GIOCATORI

        System.out.println("\n--- GIOCHI DA TAVOLO CON 4 GIOCATORI ---");
        collezione.ricercaPerNumeroGiocatori(4).forEach(g ->
                System.out.println(g.getTitolo() + " (" + g.getNumeroGiocatori() + " giocatori)")
        );


        // AGGIORNAMENTO GIOCO

        System.out.println("\n--- AGGIORNAMENTO GIOCO ID 1 ---");
        collezione.aggiornaGioco(1, "Monopoly Deluxe", 2020, 39.99);


        // RIMOZIONE GIOCO

        System.out.println("\n--- RIMOZIONE GIOCO ID 3 ---");
        collezione.rimozionePerId(3);


        // GIOCO PIÙ COSTOSO

        System.out.println("\n--- GIOCO PIÙ COSTOSO ---");
        Gioco caro = collezione.giocoConPrezzoPiuAlto();
        System.out.println(caro.getTitolo() + " - " + caro.getPrezzo() + "€");


        // MEDIA PREZZI

        System.out.println("\n--- MEDIA PREZZI ---");
        System.out.printf("%.2f€\n", collezione.mediaPrezziGiochi());

        // LISTA FINALE

        System.out.println("\n--- LISTA FINALE ---");
        collezione.listaGiochi().forEach(g ->
                System.out.println("- " + g.getTitolo() + " (" + g.getClass().getSimpleName() + ")")
        );
    }
}
