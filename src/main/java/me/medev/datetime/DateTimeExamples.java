package me.medev.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/**
 * Examples of Date-Time API usage
 */
public class DateTimeExamples {
    public static void demonstrateDateTime() {
        // Current date and time
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Creating specific dates
        LocalDate programmersDay = LocalDate.of(2025, Month.SEPTEMBER, 13);
        LocalTime meetingTime = LocalTime.of(14, 30); // 2:30 PM

        // Date calculations
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());

        // Time zones
        ZoneId tokyoZone = ZoneId.of("Asia/Tokyo");
        ZoneId newYorkZone = ZoneId.of("America/New_York");

        ZonedDateTime tokyoTime = currentDateTime.atZone(tokyoZone);
        ZonedDateTime newYorkTime = tokyoTime.withZoneSameInstant(newYorkZone);

        // Period and Duration
        Period periodUntilProgrammersDay = Period.between(today, programmersDay);
        Duration durationOfMeeting = Duration.ofHours(1).plusMinutes(30);

        // Instant - machine timestamp
        Instant timestamp = Instant.now();
        Instant oneHourLater = timestamp.plus(1, ChronoUnit.HOURS);

        // Formatting
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Output
        System.out.println("Date-Time Examples:");
        System.out.println("Today: " + today.format(dateFormatter));
        System.out.println("Current time: " + now.format(timeFormatter));
        System.out.println("Programmer's Day: " + programmersDay);
        System.out.println("\nTime Zones:");
        System.out.println("Tokyo: " + tokyoTime);
        System.out.println("New York: " + newYorkTime);
        System.out.println("\nPeriod until Programmer's Day: " + periodUntilProgrammersDay);
        System.out.println("Meeting duration: " + durationOfMeeting);

        // Parsing
        LocalDate parsedDate = LocalDate.parse("2025-12-25");
        LocalTime parsedTime = LocalTime.parse("13:30:00");
        System.out.println("\nParsed date: " + parsedDate);
        System.out.println("Parsed time: " + parsedTime);
    }
}
