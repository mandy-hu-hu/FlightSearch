import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FlightSearchTest {
    private FlightSearch search;

    @BeforeEach
    public void setUp() {
        search = new FlightSearch();
    }

    // ---------- VALID CASE ----------
    @Test
    public void testValidSearch() {
        assertTrue(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "economy", 2, 2, 1
        ));
    }

    // ---------- CONDITION 1: Total passengers 1–9 ----------
    @Test
    public void testTooManyPassengers() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "economy", 5, 3, 2
        )); // total = 10
    }

    @Test
    public void testNoPassengers() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "economy", 0, 0, 0
        ));
    }

    // ---------- CONDITION 2: Children in emergency or first class ----------
    @Test
    public void testChildrenInEmergencyRow() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", true, "30/12/2025",
                "pvg", "economy", 2, 1, 0
        ));
    }

    @Test
    public void testChildrenInFirstClass() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "first", 2, 1, 0
        ));
    }

    // ---------- CONDITION 3: Infants in emergency or business ----------
    @Test
    public void testInfantInEmergencyRow() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", true, "30/12/2025",
                "pvg", "economy", 1, 0, 1
        ));
    }

    @Test
    public void testInfantInBusinessClass() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "business", 1, 0, 1
        ));
    }

    // ---------- CONDITION 4: Max 2 children per adult ----------
    @Test
    public void testTooManyChildrenPerAdult() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "economy", 1, 3, 0
        ));
    }

    // ---------- CONDITION 5: One infant per adult ----------
    @Test
    public void testTooManyInfantsPerAdult() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "economy", 1, 0, 2
        ));
    }

    // ---------- CONDITION 6: Departure date not in the past ----------
    @Test
    public void testPastDepartureDate() {
        assertFalse(search.runFlightSearch(
                "01/01/2020", "mel", false, "05/01/2020",
                "pvg", "economy", 1, 0, 0
        ));
    }

    // ---------- CONDITION 7: Invalid date format or invalid leap date ----------
    @Test
    public void testInvalidLeapDate() {
        assertFalse(search.runFlightSearch(
                "29/02/2026", "mel", false, "05/03/2026",
                "pvg", "economy", 1, 0, 0
        ));
    }

    // ---------- CONDITION 8: Return date before departure ----------
    @Test
    public void testReturnBeforeDeparture() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "20/12/2025",
                "pvg", "economy", 1, 0, 0
        ));
    }

    // ---------- CONDITION 9: Invalid seating class ----------
    @Test
    public void testInvalidSeatingClass() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "pvg", "luxury", 1, 0, 0
        ));
    }

    // ---------- CONDITION 10: Emergency row not in economy ----------
    @Test
    public void testEmergencyRowInBusiness() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", true, "30/12/2025",
                "pvg", "business", 1, 0, 0
        ));
    }

    // ---------- CONDITION 11: Invalid or same airport ----------
    @Test
    public void testInvalidAirport() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "abc", false, "30/12/2025",
                "pvg", "economy", 1, 0, 0
        ));
    }

    @Test
    public void testSameAirport() {
        assertFalse(search.runFlightSearch(
                "25/12/2025", "mel", false, "30/12/2025",
                "mel", "economy", 1, 0, 0
        ));
    }
}
