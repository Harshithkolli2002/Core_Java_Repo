import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * This class will be a good tool to learn to deal with dates and timestamps in java
 */
public class PlayingWIthDates {
    public static void main(String[] args) {
             //dates Example -JAva.time Packages
        LocalDate currentDate= LocalDate.now();
        System.out.println("Today's date is "+currentDate+",and 5 months ago was "+currentDate.minusMonths(5));
        System.out.println("Extracting year from the date "+currentDate.getYear()+", day of the week "+currentDate.getDayOfWeek());
        System.out.println(currentDate.plusMonths(1).lengthOfMonth());
        LocalDate stringToDate=LocalDate.parse("2023-11-09", DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println("Parsed date is "+stringToDate+", adding 63 days to that date , it will be "+stringToDate.plusDays(63));
        System.out.println("========================================================");
        //Timestamp example
        LocalDateTime currentTimeStamp= LocalDateTime.now();
        System.out.println("current time is "+currentTimeStamp+",37 minutes in to the future, it will be "+currentTimeStamp.plusMinutes(37));

    }
}
