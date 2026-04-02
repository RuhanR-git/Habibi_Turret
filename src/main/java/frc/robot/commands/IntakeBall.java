package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.ShooterConfig;
import frc.robot.subsystems.IntakeSubsystem;

public class IntakeBall extends Command {
  private final IntakeSubsystem m_intake;
  private final ShooterConfig m_config;

  public IntakeBall(IntakeSubsystem intake) {
    m_intake = intake;
    m_config = intake.getConfig();
    addRequirements(m_intake);
  }

  @Override
  public void initialize() {
    // We set the speeds once in initialize or keep them in execute.
    // Using the JSON config values you set up.
    m_intake.deploy();
    m_intake.runWheels(isScheduled());
  }

  @Override
  public void execute() {
    // Most teams keep the wheels running here to ensure they don't stall
    m_intake.runIntakeWheels(m_intake.getConfig().intakeWheelsIntakeSpeed);
  }

  @Override
  public void end(boolean interrupted) {
    // Always safety first: stop everything when the button is released
    m_intake.moveIntakeArm(0);
    m_intake.runIntakeWheels(0);
  }

  @Override
  public boolean isFinished() {
    // If you add a limit switch later, you'd return true here.
    // For now, it returns false so it runs as long as you hold the button.
    return false;
  }
}