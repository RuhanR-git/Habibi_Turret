package frc.robot.subsystems;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {
  private final SparkFlex leftFlywheel, rightFlywheel;
  private final SparkMax indexerMotor, turretMotor;
  private final SparkClosedLoopController leftController, rightController;
  private double targetRPM;

  @SuppressWarnings("removal")
public ShooterSubsystem() {
    leftFlywheel = new SparkFlex(51, MotorType.kBrushless);
    rightFlywheel = new SparkFlex(52, MotorType.kBrushless);
    indexerMotor = new SparkMax(54, MotorType.kBrushless);
    turretMotor = new SparkMax(60, MotorType.kBrushless);

    leftController = leftFlywheel.getClosedLoopController();
    rightController = rightFlywheel.getClosedLoopController();

    // 2026 Vortex Config
    SparkFlexConfig vConfig = new SparkFlexConfig();
    vConfig.smartCurrentLimit(50).idleMode(IdleMode.kCoast);
    vConfig.closedLoop.p(0.1).d(0.00018); // Tuned for Vortex
    
    // Apply to left flywheel
    leftFlywheel.configure(vConfig, SparkBase.ResetMode.kResetSafeParameters, SparkBase.PersistMode.kPersistParameters);
    
    // Modify config for right flywheel (inverted) and apply
    vConfig.inverted(true);
    rightFlywheel.configure(vConfig, SparkBase.ResetMode.kResetSafeParameters, SparkBase.PersistMode.kPersistParameters);

    // Neo Config (Indexer/Turret)
    SparkMaxConfig nConfig = new SparkMaxConfig();
    nConfig.smartCurrentLimit(30).idleMode(IdleMode.kBrake);
    indexerMotor.configure(nConfig, SparkBase.ResetMode.kResetSafeParameters, SparkBase.PersistMode.kPersistParameters);
    turretMotor.configure(nConfig, SparkBase.ResetMode.kResetSafeParameters, SparkBase.PersistMode.kPersistParameters);
  }

  public void setShooterRPM(double rpm) {
    targetRPM = rpm;
    leftController.setSetpoint(rpm, ControlType.kVelocity);
    rightController.setSetpoint(rpm, ControlType.kVelocity);
  }

  public void setIndexer(double power) { indexerMotor.set(power); }
  public void setTurret(double power) { turretMotor.set(power); }

  public boolean isAtSpeed() {
    return Math.abs(leftFlywheel.getEncoder().getVelocity() - targetRPM) < 100;
  }

  public void stopAll() {
    leftFlywheel.stopMotor();
    rightFlywheel.stopMotor();
    indexerMotor.stopMotor();
    turretMotor.stopMotor();
  }
}