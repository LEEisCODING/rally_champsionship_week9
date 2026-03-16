package main;

/**
 * A rally car optimised for asphalt stages.
 *
 * <p>Single Responsibility Principle: only encapsulates asphalt-specific
 * attributes and the matching performance algorithm.</p>
 *
 * <p>Open/Closed Principle: extends {@link RallyCar} without modifying it.</p>
 *
 * <p>Liskov Substitution Principle: can replace any {@link RallyCar} reference
 * transparently – the performance formula simply differs.</p>
 *
 * <p><b>Performance formula:</b><br>
 * {@code rating = (horsepower × 1.4) + (downforce × 3.0)}<br>
 * On tarmac, aerodynamic downforce significantly increases cornering grip,
 * hence the heavier weight on that term.
 * </p>
 */
public class AsphaltCar extends RallyCar {

    /** Aerodynamic downforce in kilograms at reference speed. */
    private final double downforce;

    /**
     * @param make        manufacturer name
     * @param model       model designation
     * @param horsepower  engine power in hp
     * @param downforce   aerodynamic downforce in kg
     */
    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower);
        this.downforce = downforce;
    }

    /** @return aerodynamic downforce in kg */
    public double getDownforce() { return downforce; }

    /**
     * Calculates asphalt performance.
     *
     * <p>Formula: {@code (horsepower × 1.4) + (downforce × 3.0)}<br>
     * Tarmac stages rely on mechanical grip and aerodynamics more than
     * suspension compliance, so downforce carries a larger multiplier.</p>
     *
     * @return asphalt-surface performance rating
     */
    @Override
    public double calculatePerformance() {
        return (getHorsepower() * 1.4) + (downforce * 3.0);
    }
}
