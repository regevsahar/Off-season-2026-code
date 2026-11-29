package frc.robot.commands.Shooter;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Shooter.ShooterConstants;
import frc.robot.subsystems.Shooter.ShooterSUB;
import frc.robot.subsystems.Vision.PoseEstimator;

public class ShooterCMD extends Command {
  private final ShooterSUB shooterSub;
  private final PoseEstimator poseEstimator;

  public ShooterCMD(ShooterSUB shooter, PoseEstimator poseEstimator) {
    this.shooterSub = shooter;
    this.poseEstimator = poseEstimator;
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
      double distance = poseEstimator.getDistanceFromHub();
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