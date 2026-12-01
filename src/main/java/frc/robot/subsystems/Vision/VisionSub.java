// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Vision;

import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.lib.util.FieldUtils.FieldPoses;
import frc.lib.util.Vision.LimelightHelpers;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import org.littletonrobotics.junction.Logger;

public class VisionSub extends SubsystemBase {
  private final String limelightName;
  private final CommandSwerveDrivetrain drivetrain;

  public VisionSub(String limelightName, CommandSwerveDrivetrain drivetrain) {
    this.limelightName = limelightName;
    this.drivetrain = drivetrain;
  }

  @Override
  public void periodic() {
    double yawRateDegPerSec =
        Math.toDegrees(drivetrain.getRobotRelativeSpeeds().omegaRadiansPerSecond);

    // בזמן Disabled: סנכרון זווית ומיקום אמיתי מול ה-HUB באמצעות MegaTag1 בלבד
    if (DriverStation.isDisabled()) {
      LimelightHelpers.PoseEstimate mt1 =
          LimelightHelpers.getBotPoseEstimate_wpiBlue(limelightName);
      boolean synced = Math.abs(yawRateDegPerSec) < 5.0 && isValidMT1(mt1);
      Logger.recordOutput("Vision/DisabledSynced", synced);
      Logger.recordOutput("Vision/TagCount", mt1 != null ? mt1.tagCount : 0);

      if (synced) {
        drivetrain.resetPose(mt1.pose);
        LimelightHelpers.SetRobotOrientation(
            limelightName, mt1.pose.getRotation().getDegrees(), 0, 0, 0, 0, 0);
      }
      return;
    }

    Logger.recordOutput("Vision/DisabledSynced", false);

    double yawDeg = drivetrain.getPose().getRotation().getDegrees();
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

    double xyStdDev = Math.max(0.1, 0.08 * (mt2.avgTagDist * mt2.avgTagDist) / mt2.tagCount);

    Logger.recordOutput("Vision/EstimatedPose", mt2.pose);
    Logger.recordOutput("Vision/AvgTagDist", mt2.avgTagDist);

    drivetrain.addVisionMeasurement(
        mt2.pose, mt2.timestampSeconds, VecBuilder.fill(xyStdDev, xyStdDev, 9999999));
  }

  private boolean isValidMT1(LimelightHelpers.PoseEstimate estimate) {
    if (estimate == null || estimate.tagCount == 0 || !isInsideField(estimate)) {
      return false;
    }
    if (estimate.tagCount >= 2) {
      return true;
    }
    return estimate.rawFiducials != null
        && estimate.rawFiducials.length > 0
        && estimate.rawFiducials[0].ambiguity < 0.2
        && estimate.avgTagDist < 3.0;
  }

  private boolean isInsideField(LimelightHelpers.PoseEstimate estimate) {
    double x = estimate.pose.getX();
    double y = estimate.pose.getY();
    return x >= 0.0
        && x <= FieldPoses.LENGTH_METERS
        && y >= 0.0
        && y <= FieldPoses.WIDTH_METERS;
  }
}