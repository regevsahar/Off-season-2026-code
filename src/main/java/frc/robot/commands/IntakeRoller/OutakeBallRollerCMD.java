package frc.robot.commands.IntakeRoller;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeRoller.IntakeRollerConstants;
import frc.robot.subsystems.IntakeRoller.IntakeRollerSUB;

public class OutakeBallRollerCMD extends Command {
  private IntakeRollerSUB intakeRoller = new IntakeRollerSUB();

  public OutakeBallRollerCMD(IntakeRollerSUB intakeRoller) {
    this.intakeRoller = intakeRoller;
    addRequirements(intakeRoller);
  }

  @Override
  public void initialize() {
    System.out.println("Command Intake Roller is ON");
  }

  @Override
  public void execute() {
    intakeRoller.setOppositeSpeed((IntakeRollerConstants.rollerSpeed));
  }

  @Override
  public void end(boolean interrupted) {
    intakeRoller.stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
