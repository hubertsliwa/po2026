package agh.po.symulator;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax; // km/h

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    public Samochod(String nrRejest, String model, double predkoscMax,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = pozycja;
        this.stanWlaczenia = false;
    }

    public void wlacz() {
        silnik.uruchom();
        stanWlaczenia = true;
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        stanWlaczenia = false;
    }

    public double getAktPredkosc() {
        double przelozenie = skrzynia.getAktPrzelozenie();
        if (!stanWlaczenia || przelozenie == 0 || skrzynia.getSprzeglo().isWcisniete()) {
            return 0;
        }
        double v = silnik.getObroty() / przelozenie * 0.03;
        return Math.min(v, predkoscMax);
    }

    public void jedzDo(Pozycja cel) {
        double v = getAktPredkosc() / 3.6; // km/h -> m/s
        if (v <= 0) {
            System.out.println("Nie można jechać: włącz silnik, wrzuć bieg, zwolnij sprzęgło i dodaj gazu.");
            return;
        }
        while (!aktualnaPozycja.jestW(cel)) {
            aktualnaPozycja.przemiesc(1.0, v, cel);
        }
    }

    public double getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public Pozycja getAktPozycja() { return aktualnaPozycja; }
    public Silnik getSilnik() { return silnik; }
    public SkrzyniaBiegow getSkrzynia() { return skrzynia; }

    @Override
    public String toString() {
        return model + " [" + nrRejest + "], włączony=" + stanWlaczenia
                + "\n  " + silnik
                + "\n  " + skrzynia
                + "\n  " + skrzynia.getSprzeglo()
                + "\n  pozycja=" + aktualnaPozycja.getPozycja()
                + ", prędkość=" + String.format("%.1f", getAktPredkosc()) + " km/h";
    }
}