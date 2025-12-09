/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: Bird class implementing Animal interface.
 * Due: 12/08/2025
 * Platform/compiler: Java/Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Corina Molina
 */

import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " is flying above the circus.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " chirps softly.");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object obj) {
        // Check for reference equality
        if (this == obj)
            return true;

        // Check for null or different class
        if (obj == null || getClass() != obj.getClass())
            return false;

        // Compare fields for logical equality
        Bird other = (Bird) obj;

        return age == other.age &&
               Objects.equals(name, other.name) &&
               Objects.equals(species, other.species) &&
               Objects.equals(color, other.color);
    }

    @Override
    public String toString() {
        return "Bird [Name=" + name +
               ", Age=" + age +
               ", Species=" + species +
               ", Color=" + color + "]";
    }
}
