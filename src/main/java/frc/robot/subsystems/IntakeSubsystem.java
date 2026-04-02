package frc.robot.subsystems;

import java.io.File;
import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.ShooterConfig;

public class IntakeSubsystem extends SubsystemBase {
    private final SparkMax m_armMotor;
    private final SparkMax m_wheelMotor;
    private ShooterConfig m_config;

    public IntakeSubsystem() {
        // 1. Load the JSON configuration
        File file = new File(Filesystem.getDeployDirectory(), "shooter.json");
        try {
            m_config = new ObjectMapper().readValue(file, ShooterConfig.class);
        } catch (IOException e) {
            // Fallback to avoid a crash, or throw a runtime error
            System.err.println("COULD NOT LOAD JSON! Check src/main/deploy/shooter.json");
            throw new RuntimeException(e);
        }

        // 2. Initialize motors using IDs from the JSON
        m_armMotor = new SparkMax(m_config.intakeArmMotorID, MotorType.kBrushless);
        m_wheelMotor = new SparkMax(m_config.intakeWheelsMotorID, MotorType.kBrushless);
    }

    public void deploy() {
        // Uses the deploy speed from the JSON
        m_armMotor.set(m_config.intakeArmDeploySpeed);
    }

    public void stow() {
        // Uses the stow speed from the JSON
        m_armMotor.set(m_config.intakeArmStowSpeed);
    }

    public void runWheels(boolean reverse) {
        double speed = reverse ? m_config.intakeWheelsOuttakeSpeed : m_config.intakeWheelsIntakeSpeed;
        m_wheelMotor.set(speed);
    }

    public void stop() {
        m_armMotor.stopMotor();
        m_wheelMotor.stopMotor();
    }

    // This allows your commands to access the config if needed
    public ShooterConfig getConfig() {
        return m_config;
    }
}