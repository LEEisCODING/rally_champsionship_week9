package main;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Manages the entire rally championship: drivers, race results, and standings.
 *
 * <p><b>Singleton Pattern</b> – only one championship can be managed at a time.
 * The single instance is created lazily on the first call to
 * {@link #getInstance()} and reused thereafter.</p>
 *
 * <p><b>Static members</b>:<br>
 * {@code instance}, {@code totalDrivers}, and {@code totalRaces} are all
 * {@code static} because they describe the championship as a whole, not any
 * individual object.</p>
 *
 * <p><b>Single Responsibility Principle</b>: this class is only responsible for
 * championship-level coordination (registering entities and computing standings).
 * Statistics calculations are delegated to {@link ChampionshipStatistics}.</p>
 *
 * <p><b>Dependency Inversion Principle</b>: the races list is typed as
 * {@link RaceResult} (the interface), so the manager never depends directly on
 * {@link RallyRaceResult}.</p>
 */
public class ChampionshipManager {

    // ── Singleton infrastructure ──────────────────────────────────────────────

    /** The single instance; {@code null} until first {@link #getInstance()} call. */
    private static ChampionshipManager instance = null;

    /** Tracks how many drivers have been registered across the championship. */
    private static int totalDrivers = 0;

    /** Tracks how many races have been added to the championship. */
    private static int totalRaces = 0;

    // ── Instance data ─────────────────────────────────────────────────────────

    private final List<Driver>     drivers = new ArrayList<>();
    private final List<RaceResult> races   = new ArrayList<>();

    /** Private constructor – prevents direct instantiation. */
    private ChampionshipManager() { }

    // ── Singleton accessor ────────────────────────────────────────────────────

    /**
     * Returns the single {@code ChampionshipManager} instance, creating it on
     * the first call.
     *
     * @return the singleton instance (never {@code null})
     */
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    // ── Registration ─────────────────────────────────────────────────────────

    /**
     * Registers a driver with the championship and increments the static counter.
     *
     * @param driver the driver to register
     */
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    /**
     * Adds a completed race result to the championship and increments the counter.
     *
     * @param result the race result to record (typed as the interface)
     */
    public void addRaceResult(RaceResult result) {
        races.add(result);
        totalRaces++;
    }

    // ── Standings and queries ─────────────────────────────────────────────────

    /**
     * Returns drivers sorted by total points, descending (highest first).
     *
     * @return a new sorted list; the original {@code drivers} list is unchanged
     */
    public static List<Driver> getDriverStandings(List<Driver> drivers) {
        List<Driver> sorted = new ArrayList<>(drivers);
        sorted.sort(Comparator.comparingInt(Driver::getPoints).reversed());
        return sorted;
    }

    /**
     * Finds the driver with the most points. In case of a tie, the driver who
     * was registered first wins (stable behaviour matches real WRC tie-breaking).
     *
     * @return the championship leader, or {@code null} if no drivers exist
     */
    public static Driver getLeadingDriver(List<Driver> drivers) {
        return drivers.stream()
                .max(Comparator.comparingInt(Driver::getPoints))
                .orElse(null);
    }

    /**
     * Sums all points held by all registered drivers.
     *
     * @return total championship points distributed so far
     */
    public static int getTotalChampionshipPoints(List<Driver> drivers) {
        return drivers.stream().mapToInt(Driver::getPoints).sum();
    }

    // ── Simple getters (instance data) ────────────────────────────────────────

    /** @return mutable list of registered drivers (direct reference) */
    public List<Driver> getDrivers() { return drivers; }

    /** @return mutable list of recorded race results */
    public List<RaceResult> getRaces() { return races; }

    /** @return number of drivers registered since the championship started */
    public static int getTotalDrivers() { return totalDrivers; }

    /** @return number of races added since the championship started */
    public static int getTotalRaces() { return totalRaces; }
}
