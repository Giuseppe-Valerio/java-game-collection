package it.epicode.classi;

public class VideoGioco extends Gioco{
    private String piattaforma;
    private int durataGiocoOre;
    private Genere genere;

    public VideoGioco(int idGioco, String titolo, int annoPubblicazione, double prezzo, String piattaforma, int durataGiocoOre, Genere genere) {
        super(idGioco, titolo, annoPubblicazione, prezzo);
        this.piattaforma = piattaforma;
        this.durataGiocoOre = durataGiocoOre;
        this.genere = genere;
    }

    public String getPiattaforma() {
        return piattaforma;
    }

    public void setPiattaforma(String piattaforma) {
        this.piattaforma = piattaforma;
    }

    public int getDurataGiocoOre() {
        return durataGiocoOre;
    }

    public void setDurataGiocoOre(int durataGiocoOre) {
        this.durataGiocoOre = durataGiocoOre;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    @Override
    public String toString() {
        return "VideoGioco{" +
                "piattaforma='" + piattaforma + '\'' +
                ", durataGiocoOre=" + durataGiocoOre +
                ", genere=" + genere +
                '}';
    }

}
