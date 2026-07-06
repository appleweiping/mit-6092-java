/*
 * MIT 6.092 - Assignment 1: GravityCalculator
 *
 * Computes the distance an object falls in Earth's gravity after 10 seconds.
 *
 * Output of the UNMODIFIED starter program (Part One):
 *   The object's position after 10.0 seconds is 0.0 m.
 *
 * (finalPosition was hard-coded to 0.0 in the starter, so it printed 0.0.)
 *
 * Formula (Part Two):  x(t) = 0.5 * a * t^2 + vi * t + xi
 *   a  = -9.81 m/s^2   (acceleration, Earth's gravity)
 *   t  = 10 s          (falling time)
 *   vi = 0 m/s         (initial velocity)
 *   xi = 0 m           (initial position)
 * Correct result: -490.5 m
 */
class GravityCalculator {
    public static void main(String[] arguments) {
        double gravity = -9.81; // Earth's gravity in m/s^2
        double initialVelocity = 0.0;
        double fallingTime = 10.0;
        double initialPosition = 0.0;

        // x(t) = 0.5 * a * t^2 + vi * t + xi
        double finalPosition =
                0.5 * gravity * fallingTime * fallingTime
                + initialVelocity * fallingTime
                + initialPosition;

        System.out.println("The object's position after " + fallingTime +
                " seconds is " + finalPosition + " m.");
    }
}
