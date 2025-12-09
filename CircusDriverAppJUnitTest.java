
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Luna", 1, "Parrot", "Green");
        circus.addAnimal(bird);

        ArrayList<Animal> animals = circus.getAnimals();

        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Luna", animals.get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Rex", 5, "Pitbull", "Gray"));
        circus.addAnimal(new Bird("Sky", 2, "Macaw", "Blue"));

        ArrayList<Animal> animals = circus.getAnimals();

        assertEquals(2, animals.size());
        assertEquals("Rex", animals.get(0).getName());
        assertEquals("Sky", animals.get(1).getName());
    }
    
    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("Max", 7, "Bulldog", "Brown"));
        circus.addAnimal(new Bird("Kiwi", 2, "Parakeet", "Green"));
        circus.addAnimal(new Lion("Simba", 4, "African Lion", "Gold"));

        circus.sortAnimalsByAge();

        ArrayList<Animal> animals = circus.getAnimals();

        assertEquals("Kiwi", animals.get(0).getName());  // age 2
        assertEquals("Simba", animals.get(1).getName()); // age 4
        assertEquals("Max", animals.get(2).getName());   // age 7
    }
    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Charlie", 3, "Beagle", "White"));
        circus.addAnimal(new Bird("Bella", 1, "Parrot", "Green"));
        circus.addAnimal(new Horse("Apollo", 5, "Stallion", "Black"));

        circus.sortAnimalsByName();

        ArrayList<Animal> animals = circus.getAnimals();

        assertEquals("Apollo", animals.get(0).getName());
        assertEquals("Bella", animals.get(1).getName());
        assertEquals("Charlie", animals.get(2).getName());
    }


    @Test
    void testSearchAnimalByName() {
        circus.addAnimal(new Dog("Milo", 4, "Husky", "White"));
        circus.addAnimal(new Bird("Sunny", 2, "Canary", "Yellow"));

        Animal found = circus.searchAnimalByName("Sunny");

        assertNotNull(found);
        assertEquals("Sunny", found.getName());
        assertTrue(found instanceof Bird);

        // Test not found
        assertNull(circus.searchAnimalByName("Ghost"));
    }

     @Test
     void testAddAndDisplayTickets() {

         Ticket t1 = new Ticket(
                 20.0,
                 DayOfWeek.MONDAY,
                 Ticket.CustomerType.ADULT,
                 Ticket.SeatLocation.LOWER,
                 1
         );

         Ticket t2 = new Ticket(
                 20.0,
                 DayOfWeek.FRIDAY,
                 Ticket.CustomerType.STUDENT,
                 Ticket.SeatLocation.T_LEVEL,
                 2
         );

         circus.addTicket(t1);
         circus.addTicket(t2);

         ArrayList<Ticket> tickets = circus.getTickets();

         assertEquals(2, tickets.size());
         assertEquals(DayOfWeek.MONDAY, tickets.get(0).getDay());
         assertEquals(DayOfWeek.FRIDAY, tickets.get(1).getDay());
         assertEquals(2, tickets.get(1).getQuantity());
     } 
}



