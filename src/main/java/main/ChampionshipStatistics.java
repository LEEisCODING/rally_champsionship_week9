package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class with static methods for championship statistics.
 *
 * <p>Single Responsibility Principle: this class handles only statistical
 * calculations. It has no state and no relationship with registration or
 * race management (those belong to {@link ChampionshipManager}).</p>
 *
 * <p>All methods are {@code static} because statistics are derived from
 * provided data; no instance is ever needed.</p>
 *
 * <p>The constructor is private to prevent instantiation – this is a pure
 * utility class.</p>
 */
public class ChampionshipStatistics {

    /** Not instantiable. */
    private ChampionshipStatistics() { }

    // ── Static utility methods ────────────────────────────────────────────────

    /**
     * Calculates the mean points per driver.
     *
     * @param drivers list of registered drivers
     * @return average points, or {@code 0.0} if the list is empty
     */
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) return 0.0;
        int total = drivers.stream().mapToInt(Driver::getPoints).sum();
        return (double) total / drivers.size();
    }

    /**
     * Finds the country whose drivers have accumulated the most total points.
     *
     * <p>Points from all drivers sharing a country are summed. In case of a
     * tie, the first country encountered in the list wins.</p>
     *
     * @param drivers list of registered drivers
     * @return the name of the most successful country, or {@code "N/A"} if empty
     */
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        if (drivers == null || drivers.isEmpty()) return "N/A";

        // Accumulate points per country
        Map<String, Integer> pointsByCountry = new HashMap<>();
        for (Driver driver : drivers) {
            pointsByCountry.merge(driver.getCountry(), driver.getPoints(), Integer::sum);
        }

        // Return the country with the highest total
        return pointsByCountry.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
    }

    /**
     * Returns the total number of races held.
     *
     * <p>Delegates to the static counter maintained by
     * {@link ChampionshipManager#getTotalRaces()} so the value is always
     * consistent regardless of how many times races are queried.</p>
     *
     * @return number of races held in the championship so far
     */
    public static int getTotalRacesHeld() {
        return ChampionshipManager.getTotalRaces();
    }
}
