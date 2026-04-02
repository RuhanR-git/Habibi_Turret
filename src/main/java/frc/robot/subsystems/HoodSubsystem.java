package frc.robot.subsystems;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public final class HoodSubsystem extends SubsystemBase {
    private final Servo actuator;
    private double targetPosition = 0.5;
    
    // Physical limits of your specific linear actuator
    private static final double kMinPosition = 0.05; 
    private static final double kMaxPosition = 0.85;

    public HoodSubsystem(int channel) {
        actuator = new Servo(channel);

        // Standard linear actuator bounds for 2026 
        // (Ensures the PWM pulse width matches the actuator's stroke)
        actuator.setBoundsMicroseconds(2000, 1800, 1500, 1200, 1000);
    }

    public void setPosition(double position) {
        targetPosition = MathUtil.clamp(position, kMinPosition, kMaxPosition);
        actuator.set(targetPosition);
    }

    public double getTargetPosition() { 
        return targetPosition; 
    }

    public boolean isAtPosition() {
        // Without an external encoder, we assume it's "at position" 
        // You could add a Timer check here if you want to be precise.
        return true; 
    }
}