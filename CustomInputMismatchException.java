/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Custom exception thrown when menu input is not a number.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

import java.util.InputMismatchException;

/** Custom exception class for input mismatches. */
public class CustomInputMismatchException extends InputMismatchException {
	private static final long serialVersionUID = 1L;

	/**
	 * Creates the exception with a message.
	 * 
	 * @param message the error message
	 */
	public CustomInputMismatchException(String message) {
		super(message);
	}
}
