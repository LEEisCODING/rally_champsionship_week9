package main;

import java.util.List;

/**
 * Entry point for the Rally Championship Management System.
 *
 * <p>Demonstrates the complete feature set:</p>
 * <ul>
 *   <li>Singleton {@link ChampionshipManager} retrieval</li>
 *   <li>Driver registration with injected car objects</li>
 *   <li>Two simulated races (gravel and asphalt)</li>
 *   <li>Car switching between races</li>
 *   <li>Championship standings and statistics output</li>
 *   <li>Performance ratings for both car types</li>
 * </ul>
 */
public class RallyChampionship {

    public static void main(String[] args) {

        // ── 1. Get the singleton ChampionshipManager ──────────────────────────
        ChampionshipManager championship = ChampionshipManager.getInstance();

        // ── 2. Create cars (Dependency Injection: cars injected into drivers) ──

        // Gravel cars  –  performance = (hp × 1.2) + (suspensionTravel × 25)
        // Toyota GR Yaris: 300 × 1.2 + 5.3 × 25 = 360 + 132.5 = 492.5
        GravelCar gravelCar1 = new GravelCar("Toyota",  "GR Yaris Rally1",   300, 5.30);
        GravelCar gravelCar2 = new GravelCar("Hyundai", "i20 N Rally1",      300, 5.10);
        GravelCar gravelCar3 = new GravelCar("Ford",    "Puma Rally1",       300, 5.00);
        GravelCar gravelCar4 = new GravelCar("Hyundai", "i20 N Rally1 MKII", 300, 4.90);

        // Asphalt cars – performance = (hp × 1.4) + (downforce × 3.0)
        // Toyota tarmac spec: 300 × 1.4 + 24.0 × 3.0 = 420 + 72 = 492.0
        AsphaltCar asphaltCar1 = new AsphaltCar("Toyota",  "GR Yaris Rally1 Tarmac",   300, 24.0);
        AsphaltCar asphaltCar2 = new AsphaltCar("Ford",    "Puma Rally1 Tarmac",       300, 22.0);
        AsphaltCar asphaltCar3 = new AsphaltCar("Hyundai", "i20 N Rally1 Tarmac",      300, 20.0);
        AsphaltCar asphaltCar4 = new AsphaltCar("Hyundai", "i20 N Rally1 MKII Tarmac", 300, 18.0);

        // ── 3. Create and register drivers (each starts with a gravel car) ─────
        Driver ogier     = new Driver("Sébastien Ogier",  "France",  gravelCar1);
        Driver rovanpera = new Driver("Kalle Rovanperä",  "Finland", gravelCar2);
        Driver tanak     = new Driver("Ott Tänak",        "Estonia", gravelCar3);
        Driver neuville  = new Driver("Thierry Neuville", "Belgium", gravelCar4);

        championship.registerDriver(ogier);
        championship.registerDriver(rovanpera);
        championship.registerDriver(tanak);
        championship.registerDriver(neuville);

        // ── 4a. Race 1 – Rally Finland (Gravel) ──────────────────────────────
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier,     1, 25);
        race1.recordResult(tanak,     2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville,  4, 12);
        championship.addRaceResult(race1);

        // ── 5. Car switch between races (all drivers switch to asphalt spec) ──
        ogier.setCar(asphaltCar1);
        tanak.setCar(asphaltCar2);
        rovanpera.setCar(asphaltCar3);
        neuville.setCar(asphaltCar4);

        // ── 4b. Race 2 – Monte Carlo Rally (Asphalt) ─────────────────────────
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville,  2, 18);
        race2.recordResult(ogier,     3, 15);
        race2.recordResult(tanak,     4, 12);
        championship.addRaceResult(race2);

        // ═════════════════════════════════════════════════════════════════════
        //  OUTPUT SECTION
        // ═════════════════════════════════════════════════════════════════════

        List<Driver> drivers = championship.getDrivers();

        // ── Championship Standings ────────────────────────────────────────────
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getDriverStandings(drivers);
        for (int i = 0; i < standings.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, standings.get(i));
        }

        // ── Championship Leader ───────────────────────────────────────────────
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver(drivers);
        if (leader != null) {
            System.out.printf("%s with %d points%n", leader.getName(), leader.getPoints());
        }

        // ── Championship Statistics ───────────────────────────────────────────
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: "   + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(drivers));
        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(drivers));
        System.out.println("Total Championship Points: "
                + ChampionshipManager.getTotalChampionshipPoints(drivers));

        // ── Race Results ──────────────────────────────────────────────────────
        System.out.println("\n===== RACE RESULTS =====");
        for (RaceResult result : championship.getRaces()) {
            // Safe cast: all RaceResult instances in this system are RallyRaceResult
            ((RallyRaceResult) result).printResults();
            System.out.println();
        }

        // ── Car Performance Ratings ───────────────────────────────────────────
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car  (%s %s)  Performance: %.1f%n",
                gravelCar1.getMake(), gravelCar1.getModel(),
                gravelCar1.calculatePerformance());
        System.out.printf("Asphalt Car (%s %s) Performance: %.1f%n",
                asphaltCar1.getMake(), asphaltCar1.getModel(),
                asphaltCar1.calculatePerformance());
    }
}
