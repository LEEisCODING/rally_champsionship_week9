package main;

/**
 * A rally car optimised for gravel stages.
 *
 * <p>Single Responsibility Principle: only encapsulates gravel-specific
 * attributes and the matching performance algorithm.</p>
 *
 * <p>Open/Closed Principle: extends {@link RallyCar} without modifying it.</p>
 *
 * <p>Liskov Substitution Principle: can replace any {@link RallyCar} reference
 * transparently – the performance formula simply differs.</p>
 *
 * <p><b>Performance formula:</b><br>
 * {@code rating = (horsepower × 1.2) + (suspensionTravel × 25)}<br>
 * Gravel stages reward wheel articulation (long suspension travel) and raw power.
 * </p>
 */
public class GravelCar extends RallyCar {

    /** Long-travel suspension is key on loose gravel (measured in centimetres). */
    private final double suspensionTravel;

    /**
     * @param make             manufacturer name
     * @param model            model designation
     * @param horsepower       engine power in hp
     * @param suspensionTravel wheel travel in centimetres
     */
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower);
        this.suspensionTravel = suspensionTravel;
    }

    /** @return suspension travel in centimetres */
    public double getSuspensionTravel() { return suspensionTravel; }

    /**
     * Calculates gravel performance.
     *
     * <p>Formula: {@code (horsepower × 1.2) + (suspensionTravel × 25)}<br>
     * Both power and wheel travel contribute; gravel stages favour
     * suspension compliance over aerodynamics.</p>
     *
     * @return gravel-surface performance rating
     */
    @Override
    public double calculatePerformance() {
        return (getHorsepower() * 1.2) + (suspensionTravel * 25);
    }
}
