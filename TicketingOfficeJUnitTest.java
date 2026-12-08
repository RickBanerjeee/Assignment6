import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Green", 30.0, 20.0);
    }

    @Test
    void testConstructor() {
        assertEquals("Green", office.getColor());
        assertEquals(30.0, office.getLength(), 0.001);
        assertEquals(20.0, office.getWidth(), 0.001);
        assertEquals("TicketingOffice", office.getBuildingType());
    }

    @Test
    void testSetSize() {
        office.setSize(45.5, 25.5);
        assertEquals(45.5, office.getLength(), 0.001);
        assertEquals(25.5, office.getWidth(), 0.001);
    }

    @Test
    void testSetColor() {
        office.setColor("Yellow");
        assertEquals("Yellow", office.getColor());
    }

    @Test
    void testSetBuildingType() {
        office.setBuildingType("Booth");
        assertEquals("Booth", office.getBuildingType());
    }

    @Test
    void testToString() {
        String expected = "TicketingOffice [Type: TicketingOffice, Color: Green, Length: 30.0, Width: 20.0]";
        assertEquals(expected, office.toString());
    }

}
