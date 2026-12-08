/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: TicketingOffice class that implements the Building interface.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

/**
 * TicketingOffice - a circus building. Implements the Building interface.
 */
public class TicketingOffice implements Building {
	private String color;
	private double length;
	private double width;
	private String buildingType;

	/**
	 * Creates a TicketingOffice.
	 * 
	 * @param color  the building color
	 * @param length the length
	 * @param width  the width
	 */
	public TicketingOffice(String color, double length, double width) {
		this.color = color;
		this.length = length;
		this.width = width;
		this.buildingType = "TicketingOffice";
	}

	/**
	 * Sets the size of the building.
	 * 
	 * @param length the new length
	 * @param width  the new width
	 */
	@Override
	public void setSize(double length, double width) {
		this.length = length;
		this.width = width;
	}

	/** @return the length */
	@Override
	public double getLength() {
		return length;
	}

	/** @return the width */
	@Override
	public double getWidth() {
		return width;
	}

	/** @param color the new color */
	@Override
	public void setColor(String color) {
		this.color = color;
	}

	/** @return the color */
	@Override
	public String getColor() {
		return color;
	}

	/** @param type the new building type */
	@Override
	public void setBuildingType(String type) {
		this.buildingType = type;
	}

	/** @return the building type */
	@Override
	public String getBuildingType() {
		return buildingType;
	}

	/** @return a text description of this building */
	@Override
	public String toString() {
		return String.format("TicketingOffice [Type: %s, Color: %s, Length: %.1f, Width: %.1f]", buildingType, color,
				length, width);
	}
}
