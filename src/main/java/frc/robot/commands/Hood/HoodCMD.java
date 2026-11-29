// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.Hood;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Vision.PoseEstimator;
import frc.robot.subsystems.Hood.HoodConstants;
import frc.robot.subsystems.Hood.HoodSUB;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class HoodCMD extends Command {
  private final HoodSUB hoodSub;
  private final PoseEstimator poseEstimator;

  private double distance;
  
  /** Creates a new HoodCMD. */
  public HoodCMD(HoodSUB hood, PoseEstimator poseEstimator) {
    this.hoodSub = hood;
    this.poseEstimator = poseEstimator;
    addRequirements(hoodSub);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    distance = poseEstimator.getDistanceFromHub();
    hoodSub.setTargetByDistance(distance);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    hoodSub.setTargetArc(HoodConstants.MIN_ARC);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
