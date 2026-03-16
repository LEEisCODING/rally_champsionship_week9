package main;

/**
 * Abstract base class for all rally cars.
 *
 * <p>Open/Closed Principle: the class is open for extension (new car types can
 * be added as subclasses) but closed for modification – existing code never
 * needs to change when a new surface type is introduced.</p>
 *
 * <p>Liskov Substitution Principle: every concrete subclass ({@link GravelCar},
 * {@link AsphaltCar}) can be used wherever a {@code RallyCar} is expected,
 * because they honour the same contract.</p>
 */
public abstract class RallyCar {

    private final String make;       // e.g. "Toyota"
    private final String model;      // e.g. "GR Yaris Rally1"
    private final int    horsepower;

    /**
     * @param make       manufacturer name
     * @param model      model designation
     * @param horsepower engine power output in hp
     */
    public RallyCar(String make, String model, int horsepower) {
        this.make       = make;
        this.model      = model;
        this.horsepower = horsepower;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    /** @return the manufacturer name */
    public String getMake() { return make; }

    /** @return the model designation */
    public String getModel() { return model; }

    /** @return engine power in horsepower */
    public int getHorsepower() { return horsepower; }

    // ── Abstract method ───────────────────────────────────────────────────────

    /**
     * Calculates a surface-specific performance rating.
     *
     * <p>Each subclass provides its own algorithm that factors in
     * surface-specific technical attributes (suspension travel for gravel,
     * aerodynamic downforce for asphalt).</p>
     *
     * @return a numeric performance rating (higher is better)
     */
    public abstract double calculatePerformance();
}
