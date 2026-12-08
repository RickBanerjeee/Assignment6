/*
 * Class: CMSC203
 * Instructor: Professor Ahmed Tarek
 * Description: Acrobatic class that extends the abstract class Person.
 * Due: 12/07/2026
 * Platform/compiler: Eclipse IDE, JavaSE-21 (JDK 21)
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
   Print your Name here: Sagnik Banerjee
*/

/**
 * Acrobatic - a circus employee who extends the abstract class Person.
 */
public class Acrobatic extends Person {
    private String job;

    /**
     * Creates a Acrobatic.
     * @param name the name
     * @param age the age
     * @param yearsWorked the years worked at the circus
     * @param job the job title
     */
    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    /** @return the job title */
    public String getJob() {
        return job;
    }

    /** @return a text description (name, age, years worked, job) */
    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
                getName(), getAge(), getYearsWorked(), job);
    }
}
