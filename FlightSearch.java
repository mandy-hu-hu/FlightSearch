import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class FlightSearch {
    private String departureDate;
    private String departureAirportCode;
    private boolean emergencyRowSeating;
    private String returnDate;
    private String destinationAirportCode;
    private String seatingClass;
    private int adultPassengerCount;
    private int childPassengerCount;
    private int infantPassengerCount;

    public boolean runFlightSearch(String departureDate, String departureAirportCode,
                                   boolean emergencyRowSeating, String returnDate,
                                   String destinationAirportCode, String seatingClass,
                                   int adultPassengerCount, int childPassengerCount,
                                   int infantPassengerCount) {

        boolean valid = true;

        // Condition 1: total passengers between 1 and 9 ---
        int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
        if (totalPassengers < 1 || totalPassengers > 9)
            return false;

        // Condition 2: children cannot be in emergency row or first class ---
        if ((childPassengerCount > 0) && (emergencyRowSeating || seatingClass.equals("first")))
            return false;

        // Condition 3: infants cannot be in emergency row or business class ---
        if ((infantPassengerCount > 0) && (emergencyRowSeating || seatingClass.equals("business")))
            return false;

        // Condition 4: up to 2 children per adult ---
        if (childPassengerCount > adultPassengerCount * 2)
            return false;

        // Condition 5: one infant per adult ---
        if (infantPassengerCount > adultPassengerCount)
            return false;

        // Condition 6 & 7: strict date format validation (DD/MM/YYYY, no past dates) ---
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        df.setLenient(false);
        Date depDate, retDate;
        try {
            depDate = df.parse(departureDate);
            retDate = df.parse(returnDate);
        } catch (ParseException e) {
            return false; // invalid date format or impossible date
        }

        // Departure date cannot be in the past
        Date today = new Date();
        if (depDate.before(removeTime(today)))
            return false;

        // Condition 8: return flight required and return date >= departure ---
        if (retDate.before(depDate))
            return false;

        // Condition 9: valid seating classes ---
        List<String> validClasses = Arrays.asList("economy", "premium economy", "business", "first");
        if (!validClasses.contains(seatingClass))
            return false;

        // Condition 10: only economy can have emergency row ---
        if (emergencyRowSeating && !seatingClass.equals("economy"))
            return false;

        // Condition 11: valid airports and cannot be same ---
        List<String> validAirports = Arrays.asList("syd", "mel", "lax", "cdg", "del", "pvg", "doh");
        if (!validAirports.contains(departureAirportCode) ||
            !validAirports.contains(destinationAirportCode) ||
            departureAirportCode.equals(destinationAirportCode))
            return false;

        // If all conditions are met, initialize attributes
        this.departureDate = departureDate;
        this.departureAirportCode = departureAirportCode;
        this.emergencyRowSeating = emergencyRowSeating;
        this.returnDate = returnDate;
        this.destinationAirportCode = destinationAirportCode;
        this.seatingClass = seatingClass;
        this.adultPassengerCount = adultPassengerCount;
        this.childPassengerCount = childPassengerCount;
        this.infantPassengerCount = infantPassengerCount;

        return true;
    }

    // Helper to remove time component for date comparison
    private Date removeTime(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }
}
