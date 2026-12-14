package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        Silnik silnik = new Silnik("Silnik 1.4 75KM", 120, 8000);
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło", 8, 900);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia 5b", 45, 3500, sprzeglo);
        Samochod auto = new Samochod("CB 1920P", "Honda Civic", 180,
                silnik, skrzynia, new Pozycja());

        System.out.println("Po złożeniu:\n" + auto);

        auto.wlacz();
        System.out.println("\nPo włączeniu:\n" + auto);

        try {
            skrzynia.zwiekszBieg();
        } catch (IllegalStateException e) {
            System.out.println("\nBłąd: " + e.getMessage());
        }

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zmniejszBieg();
        sprzeglo.zwolnij();
        silnik.zwiekszObroty(2000);
        System.out.println("\nPo zmianie biegów i gazie:\n" + auto);

        auto.jedzDo(new Pozycja(100, 50));
        System.out.println("\nPo jedzDo(100, 50):\n" + auto);
        System.out.println("Waga: " + auto.getWaga() + " kg");

        auto.wylacz();
        System.out.println("\nPo wyłączeniu:\n" + auto);
    }
}