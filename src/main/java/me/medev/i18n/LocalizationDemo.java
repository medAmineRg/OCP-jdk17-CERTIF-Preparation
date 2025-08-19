package me.medev.i18n;

import java.text.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Demonstrates Java localization features including:
 * - Locale handling
 * - Resource bundles
 * - Message formatting
 * - Date/Time formatting
 * - Number formatting
 */
public class LocalizationDemo {
    private static final Logger LOGGER = Logger.getLogger(LocalizationDemo.class.getName());

    /**
     * Demonstrates basic locale handling
     */
    private static void demonstrateLocales() {
        LOGGER.info("=== Locale Demonstration ===");

        // Get default locale
        Locale defaultLocale = Locale.getDefault();
        LOGGER.info(() -> "Default locale: " + defaultLocale.getDisplayName());

        // List available locales
        LOGGER.info("\nSome available locales:");
        List.of(Locale.ENGLISH, Locale.FRENCH, Locale.GERMAN)
                .forEach(locale -> LOGGER.info(() -> String.format(
                        "Locale: %s, Language: %s, Country: %s",
                        locale.getDisplayName(),
                        locale.getDisplayLanguage(),
                        locale.getDisplayCountry())));
    }

    /**
     * Demonstrates resource bundle usage
     */
    private static void demonstrateResourceBundles() {
        LOGGER.info("\n=== Resource Bundle Demonstration ===");

        // Test with different locales
        List.of(Locale.US, Locale.FRANCE, Locale.GERMANY)
                .forEach(locale -> {
                    ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
                    LOGGER.info(() -> String.format("\nMessages for %s:",
                            locale.getDisplayName()));
                    LOGGER.info(() -> "Greeting: " + bundle.getString("greeting"));
                    LOGGER.info(() -> "Farewell: " + bundle.getString("farewell"));

                    // Message formatting
                    MessageFormat welcomeFmt = new MessageFormat(
                            bundle.getString("welcome.message"), locale);
                    String welcomeMsg = welcomeFmt.format(new Object[] { "John" });
                    LOGGER.info(() -> "Welcome message: " + welcomeMsg);
                });
    }

    /**
     * Demonstrates date and time formatting
     */
    private static void demonstrateDateTimeFormatting() {
        LOGGER.info("\n=== Date/Time Formatting Demonstration ===");

        LocalDateTime now = LocalDateTime.now();
        List.of(Locale.US, Locale.FRANCE, Locale.GERMANY)
                .forEach(locale -> {
                    ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
                    LOGGER.info(() -> String.format("\nDate/Time formats for %s:",
                            locale.getDisplayName()));

                    // Date formatting
                    DateTimeFormatter dateFormatter = DateTimeFormatter
                            .ofLocalizedDate(FormatStyle.FULL)
                            .withLocale(locale);
                    String dateMsg = MessageFormat.format(
                            bundle.getString("date.today"),
                            now.format(dateFormatter));
                    LOGGER.info(() -> dateMsg);

                    // Time formatting
                    DateTimeFormatter timeFormatter = DateTimeFormatter
                            .ofLocalizedTime(FormatStyle.SHORT)
                            .withLocale(locale);
                    String timeMsg = MessageFormat.format(
                            bundle.getString("time.now"),
                            now.format(timeFormatter));
                    LOGGER.info(() -> timeMsg);

                    // Custom patterns
                    DateTimeFormatter customFormatter = DateTimeFormatter
                            .ofPattern("EEEE, MMMM d, yyyy 'at' HH:mm", locale);
                    LOGGER.info(() -> "Custom format: " + now.format(customFormatter));
                });
    }

    /**
     * Demonstrates number formatting
     */
    private static void demonstrateNumberFormatting() {
        LOGGER.info("\n=== Number Formatting Demonstration ===");

        double number = 1234567.89;
        double percentage = 0.7525;
        double currency = 49.99;

        List.of(Locale.US, Locale.FRANCE, Locale.GERMANY)
                .forEach(locale -> {
                    ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);
                    LOGGER.info(() -> String.format("\nNumber formats for %s:",
                            locale.getDisplayName()));

                    // Number formatter
                    NumberFormat numberFmt = NumberFormat.getNumberInstance(locale);

                    // Percentage formatter
                    NumberFormat percentFmt = NumberFormat.getPercentInstance(locale);
                    percentFmt.setMaximumFractionDigits(1);

                    // Currency formatter
                    NumberFormat currencyFmt = NumberFormat.getCurrencyInstance(locale);

                    // Format message with all number types
                    String numberMsg = MessageFormat.format(
                            bundle.getString("number.display"),
                            numberFmt.format(number),
                            percentFmt.format(percentage),
                            currencyFmt.format(currency));
                    LOGGER.info(() -> numberMsg);
                });
    }

    /**
     * Demonstrates parsing formatted strings
     */
    private static void demonstrateParsing() {
        LOGGER.info("\n=== Parsing Demonstration ===");

        Locale.setDefault(Locale.US); // Ensure consistent parsing behavior

        try {
            // Parse number
            NumberFormat nf = NumberFormat.getInstance(Locale.US);
            Number num = nf.parse("1,234.56");
            LOGGER.info(() -> "Parsed number: " + num.doubleValue());

            // Parse percentage
            NumberFormat pf = NumberFormat.getPercentInstance(Locale.US);
            Number pct = pf.parse("75%");
            LOGGER.info(() -> "Parsed percentage: " + pct.doubleValue());

            // Parse currency
            NumberFormat cf = NumberFormat.getCurrencyInstance(Locale.US);
            Number cur = cf.parse("$49.99");
            LOGGER.info(() -> "Parsed currency: " + cur.doubleValue());

            // Parse date
            DateTimeFormatter df = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.US);
            LocalDate date = LocalDate.parse("August 19, 2025", df);
            LOGGER.info(() -> "Parsed date: " + date);

            // Parse time
            DateTimeFormatter tf = DateTimeFormatter.ofPattern("HH:mm", Locale.US);
            LocalTime time = LocalTime.parse("14:30", tf);
            LOGGER.info(() -> "Parsed time: " + time);

        } catch (ParseException e) {
            LOGGER.log(Level.SEVERE, "Error parsing formatted string", e);
        }
    }

    /**
     * Demonstrates handling of bidirectional text
     */
    private static void demonstrateBiDi() {
        LOGGER.info("\n=== Bidirectional Text Demonstration ===");

        // Create a string with mixed LTR and RTL text
        String mixedText = "Hello سلام World مرحبا!";
        LOGGER.info(() -> "Original text: " + mixedText);

        // Using Bidi class to analyze text direction
        Bidi bidi = new Bidi(mixedText, Bidi.DIRECTION_DEFAULT_LEFT_TO_RIGHT);
        LOGGER.info(() -> "Is mixed: " + bidi.isMixed());
        LOGGER.info(() -> "Base direction: " +
                (bidi.getBaseLevel() == 0 ? "Left-to-Right" : "Right-to-Left"));
        LOGGER.info(() -> "Number of runs: " + bidi.getRunCount());
    }

    public static void demonstrateAll() {
        demonstrateLocales();
        demonstrateResourceBundles();
        demonstrateDateTimeFormatting();
        demonstrateNumberFormatting();
        demonstrateParsing();
        demonstrateBiDi();
    }
}
