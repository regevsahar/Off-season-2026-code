package frc.robot.commands.Automations;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import frc.robot.commands.IntakeExtender.OpenIntakeCMD;
import frc.robot.commands.IntakeRoller.IntakeBallRollerCMD;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;
import frc.robot.subsystems.IntakeRoller.IntakeRollerSUB;

public class IntakeAutomation extends ParallelCommandGroup {
  public IntakeAutomation(IntakeSUB intake, IntakeRollerSUB intakeRoller) {
    addCommands(
        new OpenIntakeCMD(intake),
        new IntakeBallRollerCMD(intakeRoller)
    );
  }
}
