package frc.robot;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.wpi.first.wpilibj.Filesystem;
import java.io.File;
import java.io.IOException;

public class RobotConfig {
    // These must be public or have getters/setters for Jackson to see them
    public double shooterP = 0.1;
    public double shooterFF = 0.00018;
    public double intakeArmStowSpeed = -0.2;
    public double hoodMinPos = 0.05;
    public double hoodMaxPos = 0.85;

    /**
     * Loads the config from src/main/deploy/config.json
     */
    public static RobotConfig load() {
        ObjectMapper mapper = new ObjectMapper();
        File deployDir = Filesystem.getDeployDirectory();
        File configFile = new File(deployDir, "config.json");

        try {
            if (configFile.exists()) {
                return mapper.readValue(configFile, RobotConfig.class);
            } else {
                System.out.println("Config file not found! Using defaults.");
                return new RobotConfig();
            }
        } catch (IOException e) {
            System.err.println("Failed to load config: " + e.getMessage());
            return new RobotConfig();
        }
    }
}