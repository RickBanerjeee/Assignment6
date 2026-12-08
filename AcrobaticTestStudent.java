/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Student JUnit tests for Acrobatic.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Student JUnit tests for Acrobatic. */
public class AcrobaticTestStudent {

	@Test
	void testConstructorAndGetters() {
		Acrobatic p = new Acrobatic("Ann Lee", 28, 4, "Helper");
		assertEquals("Ann Lee", p.getName());
		assertEquals(28, p.getAge());
		assertEquals(4, p.getYearsWorked());
		assertEquals("Helper", p.getJob());
		assertTrue(p instanceof Person);
	}

	@Test
	void testToString() {
		Acrobatic p = new Acrobatic("Ann Lee", 28, 4, "Helper");
		assertEquals("Name: Ann Lee\nAge: 28\nYears Worked: 4\nJob: Helper", p.toString());
	}
}
