package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;
    private static final double PRZELOZENIE_WSTECZNY = 3.2;
    private static final double[] PRZELOZENIA = {3.5, 2.1, 1.4, 1.0, 0.8};
    private int iloscBiegow = PRZELOZENIA.length;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String nazwa, double waga, double cena, Sprzeglo sprzeglo) {
        super(nazwa, waga, cena);
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        if (aktualnyBieg == -1) return PRZELOZENIE_WSTECZNY;
        if (aktualnyBieg == 0) return 0.0;
        return PRZELOZENIA[aktualnyBieg - 1];
    }

    public void zwiekszBieg() {
        if (!sprzeglo.isWcisniete()) {
            throw new IllegalStateException("Sprzęgło nie jest wciśnięte");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg() {
        if (!sprzeglo.isWcisniete()) {
            throw new IllegalStateException("Sprzęgło nie jest wciśnięte");
        }
        if (aktualnyBieg > -1) {
            aktualnyBieg--;
        }
    }

    public void zerujBieg() { aktualnyBieg = 0; }

    public Sprzeglo getSprzeglo() { return sprzeglo; }

    @Override
    public String toString() {
        return "SkrzyniaBiegow{bieg=" + aktualnyBieg + "}";
    }
}
