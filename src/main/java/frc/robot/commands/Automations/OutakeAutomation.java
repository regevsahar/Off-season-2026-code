package frc.robot.commands.Automations;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import frc.robot.commands.Conveyance.BallsToIntakeCMD;
import frc.robot.commands.IntakeExtender.OpenIntakeCMD;
import frc.robot.commands.IntakeRoller.OutakeBallRollerCMD;
import frc.robot.subsystems.Coneveyance.ConveyanceSUB;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;
import frc.robot.subsystems.IntakeRoller.IntakeRollerSUB;

public class OutakeAutomation extends ParallelCommandGroup {
  public OutakeAutomation(IntakeSUB intake, IntakeRollerSUB intakeRoller, ConveyanceSUB conveyance) {
    addCommands(
        new OpenIntakeCMD(intake),
        new OutakeBallRollerCMD(intakeRoller),
        new BallsToIntakeCMD(conveyance)
    );
  }
}
