/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: Represents an acrobatic performer in Bob's Circus.
 * Due: 12/08/2025
 * Platform/compiler: Java/Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Corina Molina
 */

public class Acrobatic extends Person {
    private String job;

    public Acrobatic(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    @Override
    public String toString() {
        return "Name: " + getName() +
               "\nAge: " + getAge() +
               "\nYears Worked: " + getYearsWorked() +
               "\nJob: " + job;
    }
}

