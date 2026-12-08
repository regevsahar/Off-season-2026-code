package frc.robot.commands.IntakeExtender;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeExtender.IntakeConstants;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;

public class OpenIntakeCMD extends Command {
  private IntakeSUB intake;

  public OpenIntakeCMD(IntakeSUB intake) {
    this.intake = intake;

    addRequirements(intake);
  }

  @Override
  public void initialize() {
    System.out.println("IntakeExtender - OpenIntakeCMD, is starting");
  }

  @Override
  public void execute() {
    intake.setTargetPosition(IntakeConstants.openTargetPosition);
  }

  @Override
  public void end(boolean interrupted) {
    intake.stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
