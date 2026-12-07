package agh.po.symulator;

public class Silnik extends Komponent {
    private static final int OBROTY_JALOWE = 750;

    private int maxObroty;
    private int obroty;

    public Silnik(String nazwa, double waga, double cena) {
        this(nazwa, waga, cena, 5500);
    }

    public Silnik(String nazwa, double waga, double cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        this.obroty = OBROTY_JALOWE;
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    public int getObroty() { return obroty; }
    public int getMaxObroty() { return maxObroty; }

    public void zwiekszObroty(int delta) {
        if (obroty > 0) { // tylko gdy silnik pracuje
            this.obroty = Math.min(maxObroty, this.obroty + delta);
        }
    }

    public void zmniejszObroty(int delta) {
        if (obroty > 0) {
            this.obroty = Math.max(OBROTY_JALOWE, this.obroty - delta);
        }
    }

    @Override
    public String toString() {
        return "Silnik{obroty=" + obroty + "/" + maxObroty + "}";
    }
}