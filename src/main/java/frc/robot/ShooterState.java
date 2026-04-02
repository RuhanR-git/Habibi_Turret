package frc.robot;

import edu.wpi.first.math.interpolation.Interpolatable;

/** * Represents a "Shot" profile. 
 * Essential for the Cranberry Alarm style of high-accuracy firing.
 */
public class ShooterState implements Interpolatable<ShooterState> {
    public final double rpm;
    public final double hoodPosition;

    public ShooterState(double rpm, double hoodPosition) {
        this.rpm = rpm;
        this.hoodPosition = hoodPosition;
    }

    @Override
    public ShooterState interpolate(ShooterState endValue, double t) {
        return new ShooterState(
            this.rpm + (endValue.rpm - this.rpm) * t, 
            this.hoodPosition + (endValue.hoodPosition - this.hoodPosition) * t
        );
    }
}