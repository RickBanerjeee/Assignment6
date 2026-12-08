/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Student JUnit tests for Ticket.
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

/** Student JUnit tests for Ticket. */
public class TicketTestStudent {

	@Test
	void testWeekdayAdult() {
		assertEquals(18.0, new Ticket("Monday", 20.0, 30).calculatePrice(), 0.001);
	}

	@Test
	void testWeekendAdultNoDiscount() {
		assertEquals(20.0, new Ticket("SATURDAY", 20.0, 30).calculatePrice(), 0.001);
	}

	@Test
	void testWeekdayChild() {
		assertEquals(16.0, new Ticket("friday", 20.0, 10).calculatePrice(), 0.001);
	}

	@Test
	void testWeekendSenior() {
		assertEquals(19.0, new Ticket("Sunday", 20.0, 70).calculatePrice(), 0.001);
	}

	@Test
	void testGetters() {
		Ticket t = new Ticket("Tuesday", 12.5, 40);
		assertEquals("tuesday", t.getDayOfWeek());
		assertEquals(12.5, t.getBasePrice(), 0.001);
		assertEquals(40, t.getAge());
	}

	@Test
	void testToString() {
		assertEquals("Ticket [Day: Monday, Age: 30, Price: $18.00]", new Ticket("Monday", 20.0, 30).toString());
	}
}
