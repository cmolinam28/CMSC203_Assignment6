import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Red", 40.0, 20.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Red", office.getColor(), "Initial color is incorrect.");
        assertEquals(40.0, office.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(20.0, office.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Ticketing Office", office.getBuildingType(), "Initial building type is incorrect.");
    }

    
    @Test
    void testSetSize() {
        office.setSize(200.0, 80.0);

        assertEquals(200.0, office.getLength(), 0.001,
                     "setSize did not update length correctly.");
        assertEquals(80.0, office.getWidth(), 0.001,
                     "setSize did not update width correctly.");
    }
	
	@Test
	 void testSetColor() {
        office.setColor("Green");
        assertEquals("Green", office.getColor(),
                     "setColor did not update color correctly.");
    }


    @Test
    void testSetBuildingType() {
        office.setBuildingType("VIP Office");
        assertEquals("VIP Office", office.getBuildingType(),
                     "setBuildingType did not update building type correctly.");
    }

      
    @Test
    void testToString() {
        TicketingOffice office = new TicketingOffice("Yellow", 120.0, 60.0);

        String expected = "TicketingOffice [Color=Yellow, Length=120.0, Width=60.0, Type=Ticketing Office]";

        assertEquals(expected, office.toString(), "toString output is incorrect");
    }





    
    
}
