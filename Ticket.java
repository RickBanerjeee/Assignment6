/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Ticket class: price depends on the day of the week and the customer's age.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

/**
 * A circus ticket. Weekdays get 10% off; children (under 13) get 10% off;
 * seniors (65+) get 5% off.
 */
public class Ticket {
	private double basePrice;
	private String dayOfWeek;
	private int age;

	/**
	 * Creates a ticket.
	 * 
	 * @param dayOfWeek the day of the week (any letter case)
	 * @param basePrice the regular ticket price
	 * @param age       the customer's age
	 */
	public Ticket(String dayOfWeek, double basePrice, int age) {
		this.basePrice = basePrice;
		this.age = age;
		this.dayOfWeek = dayOfWeek.toLowerCase();
	}

	/** @return the base price */
	public double getBasePrice() {
		return basePrice;
	}

	/** @return the day of the week (lower case) */
	public String getDayOfWeek() {
		return dayOfWeek;
	}

	/** @return the customer's age */
	public int getAge() {
		return age;
	}

	/**
	 * Calculates the ticket price based on day of week and age. Discounts are added
	 * together, as in the sample run.
	 * 
	 * @return the final price
	 */
	public double calculatePrice() {
		double discount = 0.0;

		// Apply discounts for weekdays
		switch (dayOfWeek) {
		case "monday":
		case "tuesday":
		case "wednesday":
		case "thursday":
		case "friday":
			discount += 0.10;
			break;
		default:
			break; // weekend: no day discount
		}

		// Apply age-based discounts
		if (age < 13) {
			discount += 0.10; // child
		} else if (age >= 65) {
			discount += 0.05; // senior
		}

		return basePrice * (1.0 - discount);
	}

	/** Displays the ticket details. */
	public void displayTicketDetails() {
		System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n", age,
				dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
	}

	/** @return a text description of the ticket */
	@Override
	public String toString() {
		return String.format("Ticket [Day: %s, Age: %d, Price: $%.2f]",
				dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), age, calculatePrice());
	}
}
