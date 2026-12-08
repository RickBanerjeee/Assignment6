/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Student JUnit tests for Arena.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Student JUnit tests for Arena. */
public class ArenaTestStudent {
	private Arena b;

	@BeforeEach
	void setUp() {
		b = new Arena("Blue", 100.0, 50.0);
	}

	@Test
	void testConstructor() {
		assertEquals("Blue", b.getColor());
		assertEquals(100.0, b.getLength(), 0.001);
		assertEquals(50.0, b.getWidth(), 0.001);
		assertEquals("Arena", b.getBuildingType());
		assertTrue(b instanceof Building);
	}

	@Test
	void testSetSize() {
		b.setSize(80.5, 40.25);
		assertEquals(80.5, b.getLength(), 0.001);
		assertEquals(40.25, b.getWidth(), 0.001);
	}

	@Test
	void testSetColor() {
		b.setColor("Red");
		assertEquals("Red", b.getColor());
	}

	@Test
	void testSetBuildingType() {
		b.setBuildingType("Tent");
		assertEquals("Tent", b.getBuildingType());
	}

	@Test
	void testToString() {
		assertEquals("Arena [Type: Arena, Color: Blue, Length: 100.0, Width: 50.0]", b.toString());
	}
}
