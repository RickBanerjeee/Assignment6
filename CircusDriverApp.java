/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Driver class with the menu that demonstrates all circus classes.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Driver class: menu-driven demonstration of all circus classes. */
public class CircusDriverApp {

	/**
	 * Program entry point.
	 * 
	 * @param args not used
	 */
	public static void main(String[] args) {
		Circus circus = new Circus();
		Scanner scanner = new Scanner(System.in);
		boolean exit = false;

		System.out.println("Welcome to Bob's Circus Management System!");

		while (!exit) {
			try {
				// Display menu
				System.out.println("\nMenu:");
				System.out.println("1. Add Animal");
				System.out.println("2. Add Person");
				System.out.println("3. Add Building");
				System.out.println("4. Generate Ticket");
				System.out.println("5. Display All Animals");
				System.out.println("6. Display All Persons");
				System.out.println("7. Display All Buildings");
				System.out.println("8. Sort Animals by Age");
				System.out.println("9. Sort Animals by Name");
				System.out.println("10. Search Animal by Name");
				System.out.println("11. Exit\n");

				System.out.print("Choose an option: ");

				// Use validateInput method
				int choice = 0;
				boolean validInput = false;

				// Retry until valid input is received
				while (!validInput) {
					try {
						choice = validateInput(scanner);
						validInput = true;
					} catch (CustomInputMismatchException e) {
						System.out.println(e.getMessage()); // Print error message
						System.out.print("Choose an option: ");
					}
				}

				switch (choice) {
				case 1:
					handleAddAnimal(circus, scanner);
					break;
				case 2:
					handleAddPerson(circus, scanner);
					break;
				case 3:
					handleAddBuilding(circus, scanner);
					break;
				case 4:
					handleGenerateTicket(scanner);
					break;
				case 5:
					System.out.println("Displaying all animals:");
					System.out.println("----------------------");
					circus.displayAllAnimals();
					break;
				case 6:
					System.out.println("Displaying all persons:");
					System.out.println("----------------------");
					circus.displayAllPersons();
					break;
				case 7:
					System.out.println("Displaying all buildings:");
					System.out.println("------------------------");
					circus.displayAllBuildings();
					break;
				case 8:
					System.out.println("Sorting animals by age...");
					circus.sortAnimalsByAge();
					System.out.println("Animals sorted by age.");
					break;
				case 9:
					System.out.println("Sorting animals by name...");
					circus.sortAnimalsByName();
					System.out.println("Animals sorted by name.");
					break;
				case 10:
					System.out.print("Enter the name of the animal to search: ");
					scanner.nextLine(); // Consume the leftover newline
					String searchName = scanner.nextLine();
					circus.searchAnimalByName(searchName);
					break;
				case 11:
					exit = true;
					System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
					break;
				default:
					System.out.println("Invalid option. Please choose again.");
				}

			} catch (NoSuchElementException e) {
				exit = true; // input ended (no more lines), so stop cleanly
			} catch (Exception e) {
				System.out.println("An unexpected error occurred: " + e.getMessage());
				e.printStackTrace();
			}
		}

		scanner.close();
		System.out.println("Programmer: Sagnik Banerjee");
	}

	/**
	 * Reads a whole number; consumes bad input so the caller can retry.
	 * 
	 * @param scanner the input scanner
	 * @return the number read
	 * @throws CustomInputMismatchException if the next token is not a whole number
	 */
	private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
		try {
			return scanner.nextInt();
		} catch (InputMismatchException e) {
			scanner.next(); // discard the bad token so the loop does not repeat forever
			throw new CustomInputMismatchException("Invalid input. Please enter a whole number.");
		}
	}

	/**
	 * Prompts until a valid whole number is entered, then consumes the rest of the
	 * line.
	 */
	private static int readInt(Scanner scanner, String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				int value = validateInput(scanner);
				scanner.nextLine();
				return value;
			} catch (CustomInputMismatchException e) {
				System.out.println(e.getMessage());
			}
		}
	}

	/**
	 * Prompts until a valid number is entered, then consumes the rest of the line.
	 */
	private static double readDouble(Scanner scanner, String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				double value = scanner.nextDouble();
				scanner.nextLine();
				return value;
			} catch (InputMismatchException e) {
				scanner.next();
				System.out.println("Invalid input. Please enter a number.");
			}
		}
	}

	/** Prompts for and reads one line of text. */
	private static String readLine(Scanner scanner, String prompt) {
		System.out.print(prompt);
		return scanner.nextLine().trim();
	}

	/** Reads the details of a new animal and adds it to the circus. */
	private static void handleAddAnimal(Circus circus, Scanner scanner) {
		scanner.nextLine(); // consume leftover newline from the menu choice
		System.out.println("\nAnimal type:");
		System.out.println("1. Dog");
		System.out.println("2. Horse");
		System.out.println("3. Bird");
		System.out.println("4. Lion");
		int type = readInt(scanner, "Enter your choice: ");
		if (type < 1 || type > 4) {
			System.out.println("Invalid animal type.");
			return;
		}
		String name = readLine(scanner, "Enter name: ");
		int age = readInt(scanner, "Enter age: ");
		String detail = readLine(scanner, (type <= 2) ? "Enter breed: " : "Enter species: ");
		String color = readLine(scanner, "Enter color: ");

		Animal animal;
		switch (type) {
		case 1:
			animal = new Dog(name, age, detail, color);
			break;
		case 2:
			animal = new Horse(name, age, detail, color);
			break;
		case 3:
			animal = new Bird(name, age, detail, color);
			break;
		default:
			animal = new Lion(name, age, detail, color);
			break;
		}
		circus.addAnimal(animal);
		System.out.println("Animal added.");
		animal.move(); // demonstrate polymorphism
		animal.makeSound();
	}

	/** Reads the details of a new person and adds it to the circus. */
	private static void handleAddPerson(Circus circus, Scanner scanner) {
		scanner.nextLine(); // consume leftover newline from the menu choice
		System.out.println("\nPerson type:");
		System.out.println("1. Clerk");
		System.out.println("2. Acrobatic");
		int type = readInt(scanner, "Enter your choice: ");
		if (type < 1 || type > 2) {
			System.out.println("Invalid person type.");
			return;
		}
		String name = readLine(scanner, "Enter name: ");
		int age = readInt(scanner, "Enter age: ");
		int years = readInt(scanner, "Enter years worked: ");
		String job = readLine(scanner, "Enter job: ");

		if (type == 1) {
			circus.addPerson(new Clerk(name, age, years, job));
		} else {
			circus.addPerson(new Acrobatic(name, age, years, job));
		}
		System.out.println("Person added.");
	}

	/** Reads the details of a new building and adds it to the circus. */
	private static void handleAddBuilding(Circus circus, Scanner scanner) {
		scanner.nextLine(); // consume leftover newline from the menu choice
		System.out.println("\nBuilding type:");
		System.out.println("1. Arena");
		System.out.println("2. Ticketing Office");
		int type = readInt(scanner, "Enter your choice: ");
		if (type < 1 || type > 2) {
			System.out.println("Invalid building type.");
			return;
		}
		String color = readLine(scanner, "Enter color: ");
		double length = readDouble(scanner, "Enter length: ");
		double width = readDouble(scanner, "Enter width: ");

		if (type == 1) {
			circus.addBuilding(new Arena(color, length, width));
		} else {
			circus.addBuilding(new TicketingOffice(color, length, width));
		}
		System.out.println("Building added.");
	}

	/** Runs the ticketing dialog and prints the calculation details. */
	private static void handleGenerateTicket(Scanner scanner) {
		double totalAmount = 0;
		double basePrice;
		StringBuilder ticketDetails = new StringBuilder();
		boolean addMoreTickets = true;

		scanner.nextLine(); // consume leftover newline from the menu choice
		basePrice = readDouble(scanner, "\nEnter ticket base price: ");

		ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

		while (addMoreTickets) {
			// Select day of the week
			System.out.println("\nSelect day of the week:");
			for (int i = 0; i < DayOfWeek.values().length; i++) {
				DayOfWeek day = DayOfWeek.values()[i];
				if (day.getDiscount() > 0) {
					System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
				} else {
					System.out.printf("%d. %s%n", i + 1, day);
				}
			}
			int dayChoice = readInt(scanner, "\nEnter your choice: ");

			if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
				System.out.println("Invalid choice. Please select a valid day.");
				continue;
			}

			DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
			double dayDiscount = selectedDay.getDiscount();

			// Select customer type
			System.out.println("\nEnter customer type:");
			System.out.println("1. Child (10% discount)");
			System.out.println("2. Student (10% discount)");
			System.out.println("3. Adult");
			System.out.println("4. Senior (5% discount)");
			int customerType = readInt(scanner, "\nEnter your choice: ");

			double customerDiscount = 0.0;
			String customerTypeName = "";
			switch (customerType) {
			case 1:
				customerDiscount = 0.10;
				customerTypeName = "child";
				break;
			case 2:
				customerDiscount = 0.10;
				customerTypeName = "student";
				break;
			case 3:
				customerTypeName = "adult";
				break;
			case 4:
				customerDiscount = 0.05;
				customerTypeName = "senior";
				break;
			default:
				System.out.println("Invalid customer type. Please try again.");
				continue;
			}

			// Select seat location
			System.out.println("\nSeat Location in the Arena:");
			System.out.println("1. Lower level");
			System.out.println("2. T-level (double ticket price)");
			System.out.println("3. Upper level (5% discount)");
			int seatLocation = readInt(scanner, "\nEnter your choice: ");

			if (seatLocation < 1 || seatLocation > 3) {
				System.out.println("Invalid seat location. Please try again.");
				continue;
			}

			double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
			double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

			int numberOfTickets = readInt(scanner, "Enter number of tickets: ");
			if (numberOfTickets < 1) {
				System.out.println("Number of tickets must be at least 1.");
				continue;
			}

			// Calculate discounts and total price for this batch of tickets
			// (discounts are added together, as in the sample run)
			double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
			double unitPrice = basePrice * seatMultiplier * (1.0 - totalDiscount);
			double batchTotal = unitPrice * numberOfTickets;

			// Add to total amount
			totalAmount += batchTotal;

			// Append details of this batch to the ticket details
			ticketDetails.append(
					String.format("%d %s $%.2f (Day: %s", numberOfTickets, customerTypeName, batchTotal, selectedDay));
			if (dayDiscount > 0) {
				ticketDetails.append(String.format(", Day Discount: %.0f%%", dayDiscount * 100));
			}
			if (customerDiscount > 0) {
				ticketDetails.append(String.format(", Customer Type Discount: %.0f%%", customerDiscount * 100));
			}
			if (seatLocation == 2) {
				ticketDetails.append(", Seat: T-level (double price)");
			} else if (seatLocation == 3) {
				ticketDetails.append(String.format(", Seat Discount: %.0f%%", seatDiscount * 100));
			}
			ticketDetails.append(String.format(")%n"));

			// Ask user to add more tickets
			System.out.print("\nDo you want to add more tickets? (y/n): ");
			String response = scanner.nextLine().trim().toLowerCase();
			addMoreTickets = response.equals("y");
		}

		// Display ticket calculation details
		System.out.println("\nTicket Calculation Details:");
		System.out.println("---------------------------");
		System.out.println(ticketDetails);

		// Display final total amount
		System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
		System.out.println("Enjoy the show!");
	}
}
