package lab.zoo;

import lab.animals.Animal;
import lab.cage.Cage;

import java.util.ArrayList;
import java.util.List;

public class Zoo {

    public List<Cage<? extends Animal>> cages = new ArrayList<>();

    /**
     * Додає новий вольєр до зоопарку.
     * @param cage Вольєр для додавання.
     */
    public void addCage(Cage<? extends Animal> cage) {
        cages.add(cage);
        System.out.println("Новий вольєр додано до зоопарку.");
    }

    /**
     * Підраховує загальну кількість тварин у всіх вольєрах зоопарку.
     * @return Загальна кількість тварин.
     */
    public int getCountOfAnimals() {
        int totalAnimals = 0;
        for (Cage<? extends Animal> cage : cages) {
            totalAnimals += cage.getOccupiedSpots();
        }
        return totalAnimals;
    }
}