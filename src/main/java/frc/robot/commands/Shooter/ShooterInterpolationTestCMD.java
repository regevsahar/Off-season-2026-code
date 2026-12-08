package frc.robot.commands.Shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter.ShooterConstants;
import frc.robot.subsystems.Shooter.ShooterSUB;

public class ShooterInterpolationTestCMD extends Command {
  private final ShooterSUB shooterSub;

  public ShooterInterpolationTestCMD(ShooterSUB shooter) {
    this.shooterSub = shooter;
    addRequirements(shooterSub);
  }

  @Override
  public void initialize() {
    System.out.println("Shooter - ShooterInterpolationTestCMD, is starting");
  }

  @Override
  public void execute() {
    shooterSub.setTargetRpm(ShooterConstants.manualTargetRpm.get());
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
