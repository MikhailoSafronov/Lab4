package lab;

import lab.animals.Lion;
import lab.cage.Cage;
import lab.exceptions.AnimalNotFoundException;
import lab.exceptions.CageIsFullException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CageTest {

    private Cage<Lion> lionCage;
    private Lion alex;
    private Lion zuba;

    @BeforeEach
    void setUp() {
        lionCage = new Cage<>(1);
        alex = new Lion("Алекс");
        zuba = new Lion("Зуба");
    }

    @Test
    void testAddAnimalSuccess() {
        assertEquals(0, lionCage.getOccupiedSpots());
        lionCage.addAnimal(alex);
        assertEquals(1, lionCage.getOccupiedSpots());
    }

    @Test
    void testAddAnimalToFullCageThrowsException() {
        lionCage.addAnimal(alex);

        CageIsFullException exception = assertThrows(CageIsFullException.class, () -> {
            lionCage.addAnimal(zuba);
        });

        assertTrue(exception.getMessage().contains("Вольєр заповнений!"));
    }

    @Test
    void testRemoveAnimalSuccess() {
        lionCage.addAnimal(alex);
        assertEquals(1, lionCage.getOccupiedSpots());
        lionCage.removeAnimal(alex);
        assertEquals(0, lionCage.getOccupiedSpots());
    }

    @Test
    void testRemoveNonExistentAnimalThrowsException() {
        lionCage.addAnimal(alex);

        AnimalNotFoundException exception = assertThrows(AnimalNotFoundException.class, () -> {
            lionCage.removeAnimal(zuba);
        });

        assertTrue(exception.getMessage().contains("не знайдена у вольєрі"));
    }

    @Test
    void testGetters() {
        assertEquals(1, lionCage.getMaxCapacity());
        assertEquals(0, lionCage.getOccupiedSpots());

        lionCage.addAnimal(alex);
        assertEquals(1, lionCage.getOccupiedSpots());
    }
}