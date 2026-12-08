/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Data manager: aggregates animals, persons, buildings and tickets.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import java.util.ArrayList;
import java.util.List;

/** Manages the circus entities held in ArrayLists. */
public class Circus {
	private List<Animal> animals;
	private List<Person> persons;
	private List<Building> buildings;
	private List<Ticket> tickets;

	/** Creates an empty circus. */
	public Circus() {
		animals = new ArrayList<>();
		persons = new ArrayList<>();
		buildings = new ArrayList<>();
		tickets = new ArrayList<>();
	}

	/** @return the list of animals */
	public List<Animal> getAnimals() {
		return animals;
	}

	/** @return the list of persons */
	public List<Person> getPersons() {
		return persons;
	}

	/** @return the list of buildings */
	public List<Building> getBuildings() {
		return buildings;
	}

	/** @return the list of tickets */
	public List<Ticket> getTickets() {
		return tickets;
	}

	/** @param building the building to add */
	public void addBuilding(Building building) {
		buildings.add(building);
	}

	/** Displays all buildings. */
	public void displayAllBuildings() {
		if (buildings.isEmpty()) {
			System.out.println("No buildings to display.");
			return;
		}
		for (Building b : buildings) {
			System.out.println(b);
		}
	}

	/** @param person the person to add */
	public void addPerson(Person person) {
		persons.add(person);
	}

	/** Displays all persons. */
	public void displayAllPersons() {
		if (persons.isEmpty()) {
			System.out.println("No persons to display.");
			return;
		}
		for (Person p : persons) {
			System.out.println(p);
			System.out.println();
		}
	}

	/** @param animal the animal to add */
	public void addAnimal(Animal animal) {
		animals.add(animal);
	}

	/** Displays all animals using the toString() method. */
	public void displayAllAnimals() {
		if (animals.isEmpty()) {
			System.out.println("No animals to display.");
			return;
		}
		for (Animal a : animals) {
			System.out.println(a);
		}
	}

	/** Selection sort to sort animals by age (youngest first). */
	public void sortAnimalsByAge() {
		for (int i = 0; i < animals.size() - 1; i++) {
			int min = i;
			for (int j = i + 1; j < animals.size(); j++) {
				if (animals.get(j).getAge() < animals.get(min).getAge()) {
					min = j;
				}
			}
			swap(i, min);
		}
	}

	/** Selection sort to sort animals by name (alphabetical, ignoring case). */
	public void sortAnimalsByName() {
		for (int i = 0; i < animals.size() - 1; i++) {
			int min = i;
			for (int j = i + 1; j < animals.size(); j++) {
				if (animals.get(j).getName().compareToIgnoreCase(animals.get(min).getName()) < 0) {
					min = j;
				}
			}
			swap(i, min);
		}
	}

	/** Swaps two animals in the list. */
	private void swap(int i, int j) {
		Animal temp = animals.get(i);
		animals.set(i, animals.get(j));
		animals.set(j, temp);
	}

	/**
	 * Searches for an animal by name (linear search, ignoring case) and prints the
	 * result.
	 * 
	 * @param name the name to look for
	 * @return the animal found, or null if there is none
	 */
	public Animal searchAnimalByName(String name) {
		for (Animal a : animals) {
			if (a.getName().equalsIgnoreCase(name)) {
				System.out.println("Animal found: " + a);
				return a;
			}
		}
		System.out.println("Animal not found: " + name);
		return null;
	}

	/** @param ticket the ticket to add */
	public void addTicket(Ticket ticket) {
		tickets.add(ticket);
	}

	/** Displays all tickets. */
	public void displayAllTickets() {
		if (tickets.isEmpty()) {
			System.out.println("No tickets to display.");
			return;
		}
		for (Ticket t : tickets) {
			System.out.println(t);
		}
	}

	/**
	 * Generates a ticket and adds it to the list.
	 * 
	 * @param dayOfWeek the day of the week
	 * @param basePrice the regular price
	 * @param age       the customer's age
	 * @return the new ticket
	 */
	public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
		Ticket ticket = new Ticket(dayOfWeek, basePrice, age);
		addTicket(ticket);
		return ticket;
	}
}
