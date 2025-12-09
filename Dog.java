/*
 * Class: CMSC203 CRN 21332
 * Instructor: Grigoriy Grinberg
 * Description: Dog class implementing Animal interface.
 * Due: 12/08/2025
 * Platform/compiler: Java/Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Corina Molina
 */



public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " is running around the circus.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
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
    public Dog clone() {
        return new Dog(this.name, this.age, this.species, this.color);
    }


    @Override
    public boolean equals(Object obj) {
        // 1. Check reference equality
        if (this == obj)
            return true;

        // 2. Check null or different class
        if (obj == null || getClass() != obj.getClass())
            return false;

        // 3. Cast and compare fields
        Dog other = (Dog) obj;
        
        return this.age == other.age &&
                this.name.equals(other.name) &&
                this.species.equals(other.species) &&
                this.color.equals(other.color);
    }
    @Override
    public String toString() {
        return "Dog [Name=" + name +
                ", Age=" + age +
                ", Species=" + species +
                ", Color=" + color + "]";
    }
    
    
}    
