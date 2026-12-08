/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Student JUnit tests for Circus (add, display, sort, search, tickets).
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Student JUnit tests for Circus. */
public class CircusTestStudent {
	private Circus circus;

	@BeforeEach
	void setUp() {
		circus = new Circus();
		circus.addAnimal(new Dog("Zed", 5, "Lab", "Black"));
		circus.addAnimal(new Bird("Amy", 1, "Parrot", "Green"));
		circus.addAnimal(new Lion("Leo", 9, "Panthera leo", "Gold"));
		circus.addAnimal(new Horse("Bella", 3, "Mustang", "Brown"));
	}

	@Test
	void testAddAnimal() {
		assertEquals(4, circus.getAnimals().size());
		assertTrue(circus.getAnimals().get(0) instanceof Dog);
	}

	@Test
	void testAddPersonAndBuilding() {
		circus.addPerson(new Clerk("Ann", 30, 2, "Cashier"));
		circus.addPerson(new Acrobatic("Bo", 25, 3, "Juggler"));
		circus.addBuilding(new Arena("Red", 10, 20));
		circus.addBuilding(new TicketingOffice("Blue", 5, 5));
		assertEquals(2, circus.getPersons().size());
		assertEquals(2, circus.getBuildings().size());
	}

	@Test
	void testDisplayAnimals() {
		String out = capture(() -> circus.displayAllAnimals());
		assertTrue(out.contains("Zed"));
		assertTrue(out.contains("Amy"));
		assertTrue(out.contains("Leo"));
		assertTrue(out.contains("Bella"));
	}

	@Test
	void testDisplayEmptyLists() {
		Circus empty = new Circus();
		assertTrue(capture(() -> empty.displayAllAnimals()).contains("No animals"));
		assertTrue(capture(() -> empty.displayAllPersons()).contains("No persons"));
		assertTrue(capture(() -> empty.displayAllBuildings()).contains("No buildings"));
		assertTrue(capture(() -> empty.displayAllTickets()).contains("No tickets"));
	}

	@Test
	void testDisplayPersonsAndBuildings() {
		circus.addPerson(new Clerk("Ann", 30, 2, "Cashier"));
		circus.addBuilding(new Arena("Red", 10, 20));
		assertTrue(capture(() -> circus.displayAllPersons()).contains("Ann"));
		assertTrue(capture(() -> circus.displayAllBuildings()).contains("Arena"));
	}

	@Test
	void testSortByAge() {
		circus.sortAnimalsByAge();
		assertEquals(1, circus.getAnimals().get(0).getAge());
		assertEquals(3, circus.getAnimals().get(1).getAge());
		assertEquals(5, circus.getAnimals().get(2).getAge());
		assertEquals(9, circus.getAnimals().get(3).getAge());
	}

	@Test
	void testSortByName() {
		circus.sortAnimalsByName();
		assertEquals("Amy", circus.getAnimals().get(0).getName());
		assertEquals("Bella", circus.getAnimals().get(1).getName());
		assertEquals("Leo", circus.getAnimals().get(2).getName());
		assertEquals("Zed", circus.getAnimals().get(3).getName());
	}

	@Test
	void testSortEmptyAndSingle() {
		Circus c = new Circus();
		c.sortAnimalsByAge();
		c.sortAnimalsByName();
		c.addAnimal(new Dog("Solo", 2, "Lab", "Tan"));
		c.sortAnimalsByAge();
		assertEquals(1, c.getAnimals().size());
	}

	@Test
	void testSearchFoundIgnoresCase() {
		Animal found = circus.searchAnimalByName("bElla");
		assertNotNull(found);
		assertEquals("Bella", found.getName());
	}

	@Test
	void testSearchNotFound() {
		assertNull(circus.searchAnimalByName("Nobody"));
	}

	@Test
	void testGenerateAndDisplayTickets() {
		Ticket t = circus.generateTicket("Monday", 20.0, 30);
		assertEquals(1, circus.getTickets().size());
		assertSame(t, circus.getTickets().get(0));
		circus.addTicket(new Ticket("Sunday", 10.0, 70));
		assertEquals(2, circus.getTickets().size());
		String out = capture(() -> circus.displayAllTickets());
		assertTrue(out.contains("Monday"));
		assertTrue(out.contains("Sunday"));
	}

	private String capture(Runnable r) {
		PrintStream old = System.out;
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		System.setOut(new PrintStream(out));
		try {
			r.run();
		} finally {
			System.setOut(old);
		}
		return out.toString();
	}
}
