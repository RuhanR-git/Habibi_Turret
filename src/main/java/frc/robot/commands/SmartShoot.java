package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.ShooterState;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.HoodSubsystem;

public class SmartShoot extends Command {
  private final ShooterSubsystem shooter;
  private final HoodSubsystem hood;
  private final ShooterState state;

  public SmartShoot(ShooterSubsystem s, HoodSubsystem h, ShooterState targetState) {
    this.shooter = s;
    this.hood = h;
    this.state = targetState;
    addRequirements(s, h);
  }

  @Override
  public void initialize() {
    shooter.setShooterRPM(state.rpm);
    hood.setPosition(state.hoodPosition);
  }

  @Override
  public void execute() {
    // Only feed the ball if flywheels are spun up
    if (shooter.isAtSpeed()) {
      shooter.setIndexer(0.8);
    } else {
      shooter.setIndexer(0);
    }
  }

  @Override
  public void end(boolean interrupted) 
  {
    shooter.stopAll();
  }
}