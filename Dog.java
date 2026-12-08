/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Dog class that implements the Animal and Cloneable interfaces.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import java.util.Objects;

/**
 * Dog - a circus animal. Implements Animal and Cloneable.
 */
public class Dog implements Animal, Cloneable {
	private String name;
	private int age;
	private String breed;
	private String color;

	/**
	 * Creates a Dog.
	 * 
	 * @param name  the animal's name
	 * @param age   the animal's age in years
	 * @param breed the breed
	 * @param color the animal's color
	 */
	public Dog(String name, int age, String breed, String color) {
		this.name = name;
		this.age = age;
		this.breed = breed;
		this.color = color;
	}

	/** @return the animal's name */
	@Override
	public String getName() {
		return name;
	}

	/** @return the animal's age */
	@Override
	public int getAge() {
		return age;
	}

	/** @return the breed */
	public String getBreed() {
		return breed;
	}

	/** @return the animal's color */
	public String getColor() {
		return color;
	}

	/** Prints how this animal moves. */
	@Override
	public void move() {
		System.out.println(name + " runs on four legs.");
	}

	/** Prints the sound this animal makes. */
	@Override
	public void makeSound() {
		System.out.println(name + " barks: Woof.");
	}

	/**
	 * Two Dogs are equal when all fields match.
	 * 
	 * @param obj the object to compare
	 * @return true if equal
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		Dog other = (Dog) obj;
		return age == other.age && Objects.equals(name, other.name) && Objects.equals(breed, other.breed)
				&& Objects.equals(color, other.color);
	}

	/** @return a hash code consistent with equals */
	@Override
	public int hashCode() {
		return Objects.hash(name, age, breed, color);
	}

	/** @return a text description of this Dog */
	@Override
	public String toString() {
		return String.format("Dog [Name: %s, Age: %d, Breed: %s, Color: %s]", name, age, breed, color);
	}

	/**
	 * Creates a copy of this Dog.
	 * 
	 * @return a clone of this animal
	 */
	@Override
	public Dog clone() {
		try {
			return (Dog) super.clone(); // fields are immutable, so a shallow copy is safe
		} catch (CloneNotSupportedException e) {
			throw new AssertionError("Cloneable is implemented, should not happen", e);
		}
	}
}
