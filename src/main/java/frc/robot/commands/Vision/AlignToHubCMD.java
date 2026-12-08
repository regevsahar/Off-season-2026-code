package frc.robot.commands.Vision;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.lib.util.FieldUtils.FieldPoses;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Vision.AlignToPoseSub;

public class AlignToHubCMD extends Command {
  private final CommandSwerveDrivetrain drivetrain;
  private final AlignToPoseSub alignToPoseSub;

  private final SwerveRequest.FieldCentric alignRequest =
      new SwerveRequest.FieldCentric().withDriveRequestType(DriveRequestType.OpenLoopVoltage);
  private final SwerveRequest.Idle idleRequest = new SwerveRequest.Idle();
  private final SwerveRequest.SwerveDriveBrake brakeRequest = new SwerveRequest.SwerveDriveBrake();

  public AlignToHubCMD(CommandSwerveDrivetrain drivetrain, AlignToPoseSub alignToPoseSub) {
    this.drivetrain = drivetrain;
    this.alignToPoseSub = alignToPoseSub;
    addRequirements(drivetrain, alignToPoseSub);
  }

  @Override
  public void initialize() {
    System.out.println("Vision is onnnnnnnn!!!");
    alignToPoseSub.resetToCurrent(drivetrain.getPose());
  }

  @Override
  public void execute() {
    Pose2d currentPose = drivetrain.getPose();
    Translation2d hubPos = FieldPoses.getHubPosByAliiance();

    double omegaRadPerSec = alignToPoseSub.calculateRotationOutput(currentPose, hubPos);

    if (omegaRadPerSec == 0.0) {
     drivetrain.setControl(brakeRequest);
    } else {
  drivetrain.setControl(
      alignRequest
          .withVelocityX(0.0)
          .withVelocityY(0.0)
          .withRotationalRate(omegaRadPerSec));
}
  }

  @Override
  public void end(boolean interrupted) {
    drivetrain.setControl(idleRequest);
    alignToPoseSub.resetToCurrent(drivetrain.getPose());
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}