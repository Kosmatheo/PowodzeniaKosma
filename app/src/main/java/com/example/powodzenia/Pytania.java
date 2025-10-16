package com.example.powodzenia;

public class Pytania {
    private String pytanie;
    private int idObrazka;
    private boolean odpowiedz;
    private String podpowiedz;
    private boolean czyDobrze;

    public Pytania(String pytanie, int idObrazka, boolean odpowiedz, String podpowiedz) {
        this.pytanie = pytanie;
        this.idObrazka = idObrazka;
        this.odpowiedz = odpowiedz;
        this.podpowiedz = podpowiedz;
        czyDobrze = false;
    }

    public String getPytanie() {
        return pytanie;
    }

    public void setPytanie(String pytanie) {
        this.pytanie = pytanie;
    }

    public int getIdObrazka() {
        return idObrazka;
    }

    public void setIdObrazka(int idObrazka) {
        this.idObrazka = idObrazka;
    }

    public boolean isOdpowiedz() {
        return odpowiedz;
    }

    public void setOdpowiedz(boolean odpowiedz) {
        this.odpowiedz = odpowiedz;
    }

    public String getPodpowiedz() {
        return podpowiedz;
    }

    public void setPodpowiedz(String podpowiedz) {
        this.podpowiedz = podpowiedz;
    }

    public boolean isCzyDobrze() {
        return czyDobrze;
    }

    public void setCzyDobrze(boolean czyDobrze) {
        this.czyDobrze = czyDobrze;
    }
}
