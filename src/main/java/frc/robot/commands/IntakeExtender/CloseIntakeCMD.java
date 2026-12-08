package frc.robot.commands.IntakeExtender;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeExtender.IntakeConstants;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;

public class CloseIntakeCMD extends Command {
  private IntakeSUB intake;

  public CloseIntakeCMD(IntakeSUB intake) {
    this.intake = intake;

    addRequirements(intake);
  }

  @Override
  public void initialize() {
    System.out.println("IntakeExtender - CloseIntakeCMD, is starting");
  }

  @Override
  public void execute() {
    intake.setTargetPosition(IntakeConstants.closeTargetPosition);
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
