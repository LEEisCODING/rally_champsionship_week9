package main;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Concrete implementation of {@link RaceResult} for a single rally event.
 *
 * <p>Stores the race name, venue location, and an ordered map of finishers
 * together with the points they earned. The map preserves insertion order
 * so position 1 is always the first entry.</p>
 *
 * <p>Single Responsibility Principle: this class is only responsible for
 * holding and displaying the result data of one race.</p>
 */
public class RallyRaceResult implements RaceResult {

    private final String raceName;
    private final String location;

    /**
     * Ordered map: Driver → points awarded.
     * LinkedHashMap preserves insertion order (1st place inserted first).
     */
    private final Map<Driver, Integer> results = new LinkedHashMap<>();

    /**
     * @param raceName  human-readable race name, e.g. "Rally Finland"
     * @param location  host city / circuit, e.g. "Jyväskylä"
     */
    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
    }

    // ── RaceResult interface ──────────────────────────────────────────────────

    /**
     * Records a driver's result and immediately adds points to their season tally.
     *
     * @param driver   the finisher
     * @param position finishing position (informational; order is set by call sequence)
     * @param points   points awarded; also credited to {@code driver.addPoints()}
     */
    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points);   // update the driver's season total immediately
    }

    /**
     * Returns drivers in the order they were recorded (i.e. finishing order).
     *
     * @return list of drivers from 1st to last; never {@code null}
     */
    @Override
    public List<Driver> getResults() {
        return new ArrayList<>(results.keySet());
    }

    // ── Additional helpers ────────────────────────────────────────────────────

    /** @return the official race name */
    public String getRaceName() { return raceName; }

    /** @return the host location */
    public String getLocation() { return location; }

    /**
     * Returns the points awarded to a specific driver in this race,
     * or {@code 0} if the driver did not finish.
     *
     * @param driver the driver to look up
     * @return points earned, or 0
     */
    public int getDriverPoints(Driver driver) {
        return results.getOrDefault(driver, 0);
    }

    /**
     * Prints a formatted result table for this race to standard output.
     * Example:
     * <pre>
     * Race: Rally Finland (Jyväskylä)
     *   Position 1: Kalle Rovanperä - 25 points
     *   Position 2: Ott Tänak - 18 points
     * </pre>
     */
    public void printResults() {
        System.out.println("Race: " + raceName + " (" + location + ")");
        int position = 1;
        for (Map.Entry<Driver, Integer> entry : results.entrySet()) {
            System.out.printf("  Position %d: %s - %d points%n",
                    position++, entry.getKey().getName(), entry.getValue());
        }
    }
}
