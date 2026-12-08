package frc.robot.commands.IntakeExtender;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeExtender.IntakeConstants;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;

public class AgitateIntakeCMD extends Command {
  private final IntakeSUB intake;
  private final Timer timer = new Timer();
  private boolean movingToOpen = true;

  public AgitateIntakeCMD(IntakeSUB intake) {
    this.intake = intake;
    addRequirements(intake);
  }

  @Override
  public void initialize() {
    System.out.println("IntakeExtender - AgitateIntakeCMD, is starting");
    movingToOpen = true;
    timer.restart();
  }

  @Override
  public void execute() {
    if (timer.hasElapsed(IntakeConstants.agitateStepTimeSeconds)) {
      movingToOpen = !movingToOpen;
      timer.restart();
    }

    if (movingToOpen) {
      intake.setTargetPosition(IntakeConstants.agitateOpenPosition);
    } else {
      intake.setTargetPosition(IntakeConstants.agitateClosePosition);
    }
  }

  @Override
  public void end(boolean interrupted) {
    timer.stop();
    intake.setTargetPosition(IntakeConstants.closeTargetPosition);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}