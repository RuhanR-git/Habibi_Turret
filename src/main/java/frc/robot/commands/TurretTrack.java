package frc.robot.commands;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.LimelightHelpers;
import frc.robot.subsystems.ShooterSubsystem;

public class TurretTrack extends Command {
  private final ShooterSubsystem s_shooter;
  private final PIDController turnPID = new PIDController(0.05, 0, 0.002);

  public TurretTrack(ShooterSubsystem shooter) {
    this.s_shooter = shooter;
    addRequirements(shooter);
  }

  @Override
  public void execute() {
    if (LimelightHelpers.getTV("limelight")) {
      double tx = LimelightHelpers.getTX("limelight");
      // Use PID to calculate turret motor power based on tx error
      double output = turnPID.calculate(tx, 0);
      s_shooter.setTurret(output);
    } else {
      s_shooter.setTurret(0); // Stop if target lost
    }
  }

  @Override
  public void end(boolean interrupted) { s_shooter.setTurret(0); }
}