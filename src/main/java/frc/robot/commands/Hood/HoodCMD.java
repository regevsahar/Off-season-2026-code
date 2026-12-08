package frc.robot.commands.Hood;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Hood.HoodSUB;

public class HoodCMD extends Command {
  private final HoodSUB hoodSub;
  private final CommandSwerveDrivetrain drivetrain;

  private double distance;
  
  public HoodCMD(HoodSUB hooder, CommandSwerveDrivetrain drivetrain) {
    this.hoodSub = hooder;
    this.drivetrain = drivetrain;
    addRequirements(hoodSub);
  }

  @Override
  public void initialize() {
    System.out.println("Hood - HoodCMD, is starting");
  }

  @Override
  public void execute() {
    distance = drivetrain.getDistanceFromHub();
    hoodSub.setTargetByDistance(distance);
  }

  @Override
  public void end(boolean interrupted) {
    hoodSub.stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
