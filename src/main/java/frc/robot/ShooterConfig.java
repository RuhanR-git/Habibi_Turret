package frc.robot;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ShooterConfig {
    // Intake related settings
    public int intakeArmMotorID;
    public int intakeWheelsMotorID;
    
    public double intakeArmDeploySpeed;
    public double intakeArmStowSpeed;
    public double intakeWheelsIntakeSpeed;
    public double intakeWheelsOuttakeSpeed;

    // You can also keep your servo IDs here
    public int actuatorServoChannel;
}