import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        arena.setSize(200.0, 75.0);

        assertEquals(200.0, arena.getLength(), 0.001, "setSize did not update length correctly.");
        assertEquals(75.0, arena.getWidth(), 0.001, "setSize did not update width correctly.");
    }


    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor(), "setColor did not update color correctly.");
    }


    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType(), "setBuildingType did not update building type correctly.");
    }
      
    @Test
    void testToString() {
        String expected = "Arena [Color=Blue, Length=100.0, Width=50.0, Type=Arena]";
        assertEquals(expected, arena.toString(), "toString output is incorrect.");
    }
    
    
}
