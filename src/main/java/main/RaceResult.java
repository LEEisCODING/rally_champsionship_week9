package main;

import java.util.List;

/**
 * Contract for objects that record and expose rally race results.
 *
 * <p>Interface Segregation Principle: this interface is deliberately small –
 * it defines only the two responsibilities every race result must fulfil
 * (recording an entry, retrieving the final order). Nothing unrelated to
 * race results belongs here.</p>
 *
 * <p>Dependency Inversion Principle: high-level components such as
 * {@link ChampionshipManager} depend on this abstraction rather than on the
 * concrete {@link RallyRaceResult} class.</p>
 */
public interface RaceResult {

    /**
     * Records a driver's finishing position and the points they earned.
     *
     * @param driver   the driver who finished at {@code position}
     * @param position finishing position (1 = winner)
     * @param points   championship points awarded for this position
     */
    void recordResult(Driver driver, int position, int points);

    /**
     * Returns the list of drivers in finishing order (1st to last).
     *
     * @return ordered list of drivers; never {@code null}
     */
    List<Driver> getResults();
}
