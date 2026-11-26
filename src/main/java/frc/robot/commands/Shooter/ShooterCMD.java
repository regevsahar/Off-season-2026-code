package frc.robot.commands.Shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter.ShooterConstants;
import frc.robot.subsystems.Shooter.ShooterSUB;

public class ShooterCMD extends Command {
  private ShooterSUB shooterSub;
  
  public ShooterCMD(ShooterSUB shooter) {
    shooterSub = shooter;
    addRequirements(shooterSub);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    shooterSub.setTargetRpm(ShooterConstants.targetRpm.get());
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
