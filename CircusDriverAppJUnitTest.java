import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        java.io.PrintStream old = System.out;
        System.setOut(new java.io.PrintStream(out));
        try {
            circus.displayAllAnimals();
        } finally {
            System.setOut(old);
        }
        String text = out.toString();
        assertTrue(text.contains("Shila"));
        assertTrue(text.contains("Simba"));
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));
        circus.addAnimal(new Bird("Tweety", 1, "Canary", "Yellow"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.get(0).getAge());
        assertEquals(3, animals.get(1).getAge());
        assertEquals(6, animals.get(2).getAge());
    }

    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));
        circus.addAnimal(new Bird("Tweety", 1, "Canary", "Yellow"));
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Shila", animals.get(0).getName());
        assertEquals("Simba", animals.get(1).getName());
        assertEquals("Tweety", animals.get(2).getName());
    }

    @Test
    void testSearchAnimalByName() {
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown"));
        Animal found = circus.searchAnimalByName("Spirit");
        assertNotNull(found);
        assertEquals("Spirit", found.getName());
        assertNull(circus.searchAnimalByName("Nobody"));
    }

    @Test
    void testAddAndDisplayTickets() {
        Ticket ticket = circus.generateTicket("Monday", 20.0, 30);
        assertEquals(1, circus.getTickets().size());
        assertSame(ticket, circus.getTickets().get(0));
        assertEquals(18.0, ticket.calculatePrice(), 0.001);
        circus.addTicket(new Ticket("Saturday", 20.0, 10));
        assertEquals(2, circus.getTickets().size());
    }
}
