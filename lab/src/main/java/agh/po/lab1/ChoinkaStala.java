package agh.po.lab1;

public class ChoinkaStala {
    public static void main(String[] args) {
        final int WYSOKOSC = 5; // stała wysokość zamiast args[0]

        for (int i = 1; i <= WYSOKOSC; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
