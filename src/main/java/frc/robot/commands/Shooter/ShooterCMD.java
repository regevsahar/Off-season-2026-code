package frc.robot.commands.Shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Shooter.ShooterConstants;
import frc.robot.subsystems.Shooter.ShooterSUB;

public class ShooterCMD extends Command {
  private final ShooterSUB shooterSub;
  private final CommandSwerveDrivetrain drivetrain;

  public ShooterCMD(ShooterSUB shooter, CommandSwerveDrivetrain drivetrain) {
    this.shooterSub = shooter;
    this.drivetrain = drivetrain;
    addRequirements(shooterSub);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    double manualRpm = ShooterConstants.targetRpm.get();
    if (manualRpm > 0) {
      shooterSub.setTargetRpm(manualRpm);
    } else {
      double distance = drivetrain.getDistanceFromHub();
      shooterSub.setTargetByDistance(distance);
    }
  }

  @Override
  public void end(boolean interrupted) {
    shooterSub.stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}