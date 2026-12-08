/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Bird class that implements the Animal and Cloneable interfaces.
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
 * Bird - a circus animal. Implements Animal and Cloneable.
 */
public class Bird implements Animal, Cloneable {
	private String name;
	private int age;
	private String species;
	private String color;

	/**
	 * Creates a Bird.
	 * 
	 * @param name    the animal's name
	 * @param age     the animal's age in years
	 * @param species the species
	 * @param color   the animal's color
	 */
	public Bird(String name, int age, String species, String color) {
		this.name = name;
		this.age = age;
		this.species = species;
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

	/** @return the species */
	public String getSpecies() {
		return species;
	}

	/** @return the animal's color */
	public String getColor() {
		return color;
	}

	/** Prints how this animal moves. */
	@Override
	public void move() {
		System.out.println(name + " flies.");
	}

	/** Prints the sound this animal makes. */
	@Override
	public void makeSound() {
		System.out.println(name + " chirps: Tweet.");
	}

	/**
	 * Two Birds are equal when all fields match.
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
		Bird other = (Bird) obj;
		return age == other.age && Objects.equals(name, other.name) && Objects.equals(species, other.species)
				&& Objects.equals(color, other.color);
	}

	/** @return a hash code consistent with equals */
	@Override
	public int hashCode() {
		return Objects.hash(name, age, species, color);
	}

	/** @return a text description of this Bird */
	@Override
	public String toString() {
		return String.format("Bird [Name: %s, Age: %d, Species: %s, Color: %s]", name, age, species, color);
	}

	/**
	 * Creates a copy of this Bird.
	 * 
	 * @return a clone of this animal
	 */
	@Override
	public Bird clone() {
		try {
			return (Bird) super.clone(); // fields are immutable, so a shallow copy is safe
		} catch (CloneNotSupportedException e) {
			throw new AssertionError("Cloneable is implemented, should not happen", e);
		}
	}
}
