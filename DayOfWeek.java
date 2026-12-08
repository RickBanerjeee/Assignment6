/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Enum of the days of the week with their discount rates.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

/** Each day has a discount rate. Weekdays have 10% discount, weekends none. */
public enum DayOfWeek {
	MONDAY(0.10), TUESDAY(0.10), WEDNESDAY(0.10), THURSDAY(0.10), FRIDAY(0.10), SATURDAY(0.0), SUNDAY(0.0);

	private final double discount; // instance variable

	/** Constructor for the DayOfWeek enum. */
	DayOfWeek(double discount) {
		this.discount = discount;
	}

	/** @return the discount rate (0.10 = 10%) for this day */
	public double getDiscount() {
		return discount;
	}
}
