package lab;

import lab.animals.*;
import lab.cage.Cage;
import lab.exceptions.CageIsFullException;
import lab.zoo.Zoo;

public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo();

        Cage<Lion> lionCage = new Cage<>(2);
        Cage<Hoofed> hoofedCage = new Cage<>(3);
        Cage<Bird> birdCage = new Cage<>(4);

        myZoo.addCage(lionCage);
        myZoo.addCage(hoofedCage);
        myZoo.addCage(birdCage);

        System.out.println("\n--- Наповнення вольєрів ---");

        lionCage.addAnimal(new Lion("Сімба"));
        lionCage.addAnimal(new Lion("Муфаса"));

        hoofedCage.addAnimal(new Zebra("Марті"));
        hoofedCage.addAnimal(new Giraffe("Мелман"));

        birdCage.addAnimal(new Eagle("Скай"));

        System.out.println("\n--- Перевірка стану вольєрів ---");
        lionCage.printAnimals();
        hoofedCage.printAnimals();
        birdCage.printAnimals();

        System.out.println("\n------------------------------------");
        System.out.println("Загальна кількість тварин у зоопарку: " + myZoo.getCountOfAnimals());
        System.out.println("------------------------------------");

        System.out.println("\n--- Демонстрація винятків ---");
        try {
            System.out.println("Спроба додати тварину в заповнений вольєр...");
            lionCage.addAnimal(new Lion("Шрам"));
        } catch (CageIsFullException e) {
            System.err.println("Помилка: " + e.getMessage());
        }

        try {
            System.out.println("\nСпроба видалити тварину, якої немає у вольєрі...");
            Zebra nonExistentZebra = new Zebra("Зебра-привид");
            hoofedCage.removeAnimal(nonExistentZebra);
        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}