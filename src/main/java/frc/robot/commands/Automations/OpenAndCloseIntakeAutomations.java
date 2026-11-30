package frc.robot.commands.Automations;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.commands.IntakeExtender.CloseIntakeCMD;
import frc.robot.commands.IntakeExtender.OpenIntakeCMD;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;

public class OpenAndCloseIntakeAutomations extends SequentialCommandGroup {
  public OpenAndCloseIntakeAutomations(IntakeSUB intake) {
    addCommands(
      new CloseIntakeCMD(intake).withTimeout(0.1),
      new OpenIntakeCMD(intake).withTimeout(0.1),
      new CloseIntakeCMD(intake)
    );
  }
}
