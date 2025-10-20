package lab.cage;

import lab.animals.Animal;
import lab.exceptions.AnimalNotFoundException;
import lab.exceptions.CageIsFullException;

import java.util.ArrayList;
import java.util.List;

/**
 * Узагальнений клас для вольєра.
 * @param <T> Тип тварини, який може утримуватися у вольєрі. Має бути нащадком Animal.
 */
public class Cage<T extends Animal> {

    private final int maxCapacity;
    private final List<T> animals;

    public Cage(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        this.animals = new ArrayList<>();
    }

    /**
     * Додає тварину до вольєра.
     * @param animal Тварина для додавання.
     * @throws CageIsFullException якщо вольєр заповнений.
     */
    public void addAnimal(T animal) {
        if (animals.size() >= maxCapacity) {
            throw new CageIsFullException("Вольєр заповнений! Неможливо додати " + animal);
        }
        animals.add(animal);
        System.out.println(animal + " був доданий до вольєра.");
    }

    /**
     * Видаляє тварину з вольєра.
     * @param animal Тварина для видалення.
     * @throws AnimalNotFoundException якщо тварина не знайдена у вольєрі.
     */
    public void removeAnimal(T animal) {
        if (!animals.remove(animal)) {
            throw new AnimalNotFoundException("Тварина " + animal + " не знайдена у вольєрі.");
        }
        System.out.println(animal + " був видалений з вольєра.");
    }

    /**
     * Повертає максимальну місткість вольєра.
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /**
     * Повертає кількість зайнятих місць у вольєрі.
     */
    public int getOccupiedSpots() {
        return animals.size();
    }

    public void printAnimals() {
        System.out.println("Тварини у вольєрі (Зайнято " + getOccupiedSpots() + "/" + getMaxCapacity() + "):");
        if (animals.isEmpty()) {
            System.out.println("  -> Вольєр порожній.");
        } else {
            animals.forEach(animal -> System.out.println("  -> " + animal));
        }
    }
}