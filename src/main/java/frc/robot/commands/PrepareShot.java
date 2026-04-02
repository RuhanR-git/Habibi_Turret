package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.ShooterState;
import frc.robot.subsystems.HoodSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

public class PrepareShot extends Command
{
    private final ShooterSubsystem shooter;
    private final HoodSubsystem hood;
    private final ShooterState state;

    public PrepareShot(ShooterSubsystem shooter, HoodSubsystem hood, ShooterState state) {
        this.shooter = shooter;
        this.hood = hood;
        this.state = state;
        addRequirements(shooter, hood);
    }

    @Override
    public void initialize() {
        shooter.setShooterRPM(state.rpm);
        hood.setPosition(state.hoodPosition);
    }

    @Override
    public void execute() {
        if (shooter.isAtSpeed()) {
            shooter.setIndexer(0.8); // Fire!
        }
    }

    @Override
    public void end(boolean interrupted) {
        shooter.stopAll(); // Stop for safety on the plank
    }
}