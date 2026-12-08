package frc.robot.commands.Hood;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Hood.HoodConstants;
import frc.robot.subsystems.Hood.HoodSUB;

public class HoodInterpolationTestCMD extends Command {
  private final HoodSUB hoodSub;
  
  public HoodInterpolationTestCMD(HoodSUB hooder) {
    this.hoodSub = hooder;
    addRequirements(hoodSub);
  }

  @Override
  public void initialize() {
    System.out.println("Hood - HoodInterpolationTestCMD, is starting");
  }

  @Override
  public void execute() {
    hoodSub.setTargetArc(HoodConstants.manualTargetArc.get());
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
