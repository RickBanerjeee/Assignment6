/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Abstract class Person (provided) - base class of Clerk and Acrobatic.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

/**
 * Abstract base class for people who work at the circus.
 */
public abstract class Person {
	private String name;
	private int age;
	private int yearsWorked;

	/**
	 * Creates a Person.
	 * 
	 * @param name        the name
	 * @param age         the age
	 * @param yearsWorked years worked at the circus
	 */
	public Person(String name, int age, int yearsWorked) {
		this.name = name;
		this.age = age;
		this.yearsWorked = yearsWorked;
	}

	/** @return the name */
	public String getName() {
		return name;
	}

	/** @return the age */
	public int getAge() {
		return age;
	}

	/** @return the years worked */
	public int getYearsWorked() {
		return yearsWorked;
	}
}
