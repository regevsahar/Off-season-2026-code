// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Vision;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.lib.util.Vision.LimelightHelpers;
import frc.lib.util.FieldUtils.FieldPoses;
import org.littletonrobotics.junction.Logger;
import edu.wpi.first.math.VecBuilder;

public class VisionSub extends SubsystemBase {
  private final String limelightName;
  private final CommandSwerveDrivetrain drivetrain;  
  /** Creates a new VisionSub. */
  public VisionSub(String limelightName, CommandSwerveDrivetrain drivetrain) {
    this.limelightName = limelightName;
    this.drivetrain = drivetrain;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    double yawDeg = drivetrain.getPose().getRotation().getDegrees();
    double yawRateDegPerSec = Math.toDegrees(drivetrain.getRobotRelativeSpeeds().omegaRadiansPerSecond);

    LimelightHelpers.SetRobotOrientation(limelightName, yawDeg, yawRateDegPerSec, 0, 0, 0, 0);

    LimelightHelpers.PoseEstimate mt2 =
      LimelightHelpers.getBotPoseEstimate_wpiBlue_MegaTag2(limelightName);

    boolean isValid =
      mt2 != null
        && mt2.tagCount > 0
        && Math.abs(yawRateDegPerSec) < 360.0
        && isInsideField(mt2);

    Logger.recordOutput("Vision/HasValidTarget", isValid);
    Logger.recordOutput("Vision/TagCount", mt2 != null ? mt2.tagCount : 0);

    if (!isValid) {
      return;
    }

    double xyStdDev = Math.max(0.1, 0.7 * (mt2.avgTagDist * mt2.avgTagDist) / mt2.tagCount);

    Logger.recordOutput("Vision/EstimatedPose", mt2.pose);
    Logger.recordOutput("Vision/AvgTagDist", mt2.avgTagDist);

    
  }
}
