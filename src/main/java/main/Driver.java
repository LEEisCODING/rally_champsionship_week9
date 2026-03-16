package main;

/**
 * Represents a rally driver in the championship.
 *
 * <p>Single Responsibility Principle: this class only manages driver data
 * (name, country, points, and their assigned car). Nothing else.</p>
 *
 * <p>Dependency Inversion Principle: the car field is typed as {@link RallyCar}
 * (an abstraction), not as a concrete subclass, so a Driver works with any car.</p>
 */
public class Driver {

    private final String name;
    private final String country;
    private int points;
    private RallyCar car;          // depends on abstraction, not GravelCar/AsphaltCar

    /**
     * Creates a new Driver.
     *
     * @param name    the driver's full name
     * @param country the driver's country
     * @param car     the rally car assigned to this driver (any RallyCar subtype)
     */
    public Driver(String name, String country, RallyCar car) {
        this.name    = name;
        this.country = country;
        this.car     = car;
        this.points  = 0;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return the driver's full name */
    public String getName() { return name; }

    /** @return the driver's country */
    public String getCountry() { return country; }

    /** @return accumulated championship points */
    public int getPoints() { return points; }

    /** @return the car currently assigned to this driver */
    public RallyCar getCar() { return car; }

    // ── Setters / mutators ────────────────────────────────────────────────────

    /**
     * Replaces the driver's car (used between races).
     *
     * @param car the new car (any RallyCar subtype)
     */
    public void setCar(RallyCar car) { this.car = car; }

    /**
     * Adds points to the driver's total (negative values are ignored).
     *
     * @param points points earned in a race (must be positive)
     */
    public void addPoints(int points) {
        if (points > 0) {
            this.points += points;
        }
    }

    /** Returns a readable summary such as {@code Kalle Rovanperä (Finland): 40 points}. */
    @Override
    public String toString() {
        return name + " (" + country + "): " + points + " points";
    }
}
