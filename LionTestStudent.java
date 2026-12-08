/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Student JUnit tests for Lion.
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

/** Student JUnit tests for Lion. */
public class LionTestStudent {
	private Lion a;

	@BeforeEach
	void setUp() {
		a = new Lion("Rex", 4, "Panthera leo", "Brown");
	}

	@Test
	void testConstructorAndGetters() {
		assertEquals("Rex", a.getName());
		assertEquals(4, a.getAge());
		assertEquals("Panthera leo", a.getSpecies());
		assertEquals("Brown", a.getColor());
	}

	@Test
	void testImplementsInterfaces() {
		assertTrue(a instanceof Animal);
		assertTrue(a instanceof Cloneable);
	}

	@Test
	void testToStringContainsAllFields() {
		String s = a.toString();
		assertTrue(s.contains("Rex"));
		assertTrue(s.contains("4"));
		assertTrue(s.contains("Panthera leo"));
		assertTrue(s.contains("Brown"));
		assertTrue(s.startsWith("Lion"));
	}

	@Test
	void testMovePrintsName() {
		assertTrue(capture(() -> a.move()).contains("Rex"));
	}

	@Test
	void testMakeSoundPrintsName() {
		assertTrue(capture(() -> a.makeSound()).contains("Rex"));
	}

	@Test
	void testEqualsAndHashCode() {
		Lion same = new Lion("Rex", 4, "Panthera leo", "Brown");
		assertEquals(a, same);
		assertEquals(a.hashCode(), same.hashCode());
		assertEquals(a, a);
		assertNotEquals(a, null);
		assertNotEquals(a, "Rex");
	}

	@Test
	void testNotEqualsWhenFieldDiffers() {
		assertNotEquals(a, new Lion("Max", 4, "Panthera leo", "Brown"));
		assertNotEquals(a, new Lion("Rex", 5, "Panthera leo", "Brown"));
		assertNotEquals(a, new Lion("Rex", 4, "Other", "Brown"));
		assertNotEquals(a, new Lion("Rex", 4, "Panthera leo", "Black"));
	}

	@Test
	void testClone() {
		Lion copy = a.clone();
		assertNotSame(a, copy);
		assertEquals(a, copy);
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
