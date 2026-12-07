package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this(0, 0);
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public void przemiesc(double dt, double V, Pozycja cel) {
        double dx = cel.getX() - this.x;
        double dy = cel.getY() - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double krok = V * dt;
        if (odleglosc <= krok || odleglosc == 0) {
            this.x = cel.getX();
            this.y = cel.getY();
        } else {
            this.x += krok * (dx / odleglosc);
            this.y += krok * (dy / odleglosc);
        }
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public boolean jestW(Pozycja inna) {
        return x == inna.x && y == inna.y;
    }

    public String getPozycja() {
        return "[" + x + "; " + y + "]";
    }
}