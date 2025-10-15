package auxiliary;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Supplements {

    public static String convertLocatorToCleanString(String locator) {
        if (locator == null || locator.isEmpty()) {
            return "invalid_locator";
        }

        // Regular expression to parse the locator
        Pattern locatorPattern = Pattern.compile("Locator@(\\w+)=(.+)");
        Matcher matcher = locatorPattern.matcher(locator);

        if (matcher.matches()) {
            String locatorType = matcher.group(1).toLowerCase();
            String locatorValue = matcher.group(2);

            // Clean up the locator value
            String cleanedValue = cleanLocatorValue(locatorValue);

            return String.format("%s_%s", locatorType, cleanedValue);
        }

        return "unrecognized_locator_format";
    }

    /**
     * Cleans up the locator value to improve readability and meet specific requirements.
     *
     * @param value The raw locator value
     * @return A cleaned version of the locator value
     */
    private static String cleanLocatorValue(String value) {
        // Convert to lowercase
        value = value.toLowerCase();

        // Replace all special characters (except underscore) with underscore
        value = value.replaceAll("[^a-z0-9]+", "_");

        // Remove multiple consecutive underscores
        value = value.replaceAll("_+", "_");

        // Remove leading and trailing underscores
        value = value.replaceAll("^_|_$", "");

        // Truncate very long locator values
        int maxLength = 50;
        if (value.length() > maxLength) {
            value = value.substring(0, maxLength);
        }

        return value;
    }
}
