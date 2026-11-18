package agh.po.zadania;

import java.util.Random;
import agh.po.animals.Animal;
import agh.po.animals.Dog;
import agh.po.animals.Parrot;
import agh.po.animals.Snake;

public class Zoo {
    private Animal[] animals = new Animal[100];

    public void fillRandomAnimals() {
        Random random = new Random();
        for (int i = 0; i < animals.length; i++) {
            int choice = random.nextInt(3);
            switch (choice) {
                case 0 -> animals[i] = new Parrot("Papuga #" + i);
                case 1 -> animals[i] = new Dog("Pies #" + i);
                case 2 -> animals[i] = new Snake("Wąż #" + i);
            }
        }
    }

    public int countTotalLegs() {
        int totalLegs = 0;
        for (Animal animal : animals) {
            if (animal != null) {
                totalLegs += animal.getLegs();
            }
        }
        return totalLegs;
    }

    public void processAnimals() {
        for (Animal animal : animals) {
            String description = animal.getDescription();
            int legs = animal.getLegs();
            animal.makeSound();
            System.out.println(description);
        }
    }

    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        zoo.fillRandomAnimals();
        System.out.println("Suma nóg wszystkich zwierząt w Zoo: " + zoo.countTotalLegs());
        zoo.processAnimals();
    }
}