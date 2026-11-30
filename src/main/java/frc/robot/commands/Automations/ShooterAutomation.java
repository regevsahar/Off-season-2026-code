package frc.robot.commands.Automations;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitUntilCommand;
import frc.robot.commands.Conveyance.BallsToThroatCMD;
import frc.robot.commands.Hood.HoodCMD;
import frc.robot.commands.Shooter.ShooterCMD;
import frc.robot.commands.ShooterConveyance.ShooterConveyanceCMD;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Coneveyance.ConveyanceSUB;
import frc.robot.subsystems.Hood.HoodSUB;
import frc.robot.subsystems.Shooter.ShooterSUB;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;

public class ShooterAutomation extends ParallelCommandGroup {
  public ShooterAutomation(
      ShooterSUB shooter,
      HoodSUB hood,
      ConveyanceSUB conveyance,
      ShooterConveyanceSUB shooterConveyance,
      CommandSwerveDrivetrain drivetrain) {
    addCommands(
      new ShooterCMD(shooter, drivetrain),
      new HoodCMD(hood, drivetrain),
      new WaitUntilCommand(() -> shooter.isAtTarget() && hood.isAtTarget())
      .andThen(
        new ShooterConveyanceCMD(shooterConveyance)
          .alongWith(
            new BallsToThroatCMD(conveyance)
          )
      )
    );
  }
}