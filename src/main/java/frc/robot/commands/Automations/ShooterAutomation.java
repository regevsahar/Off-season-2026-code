package frc.robot.commands.Automations;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.filter.Debouncer.DebounceType;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitUntilCommand;
import frc.robot.commands.Hood.HoodCMD;
import frc.robot.commands.IntakeExtender.AgitateIntakeCMD;
import frc.robot.commands.Shooter.ShooterCMD;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Coneveyance.ConveyanceConstants;
import frc.robot.subsystems.Coneveyance.ConveyanceSUB;
import frc.robot.subsystems.Hood.HoodSUB;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;
import frc.robot.subsystems.Shooter.ShooterSUB;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceConstants;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;

public class ShooterAutomation extends ParallelCommandGroup {
  public ShooterAutomation(
      ShooterSUB shooter,
      HoodSUB hood,
      ConveyanceSUB conveyance,
      ShooterConveyanceSUB shooterConveyance,
      IntakeSUB intake,
      CommandSwerveDrivetrain drivetrain) {

    Debouncer readyDebouncer = new Debouncer(0.08, DebounceType.kRising);

    addCommands(
        new ShooterCMD(shooter, drivetrain),
        new HoodCMD(hood, drivetrain),
        Commands.run(
                () -> {
                  boolean isReady =
                      readyDebouncer.calculate(shooter.isAtTarget() && hood.isAtTarget());
                  SmartDashboard.putBoolean("Shooter/IsFeeding", isReady);

                  if (isReady) {
                    conveyance.ballsToThroat(ConveyanceConstants.CONVEYANCE_SPEED_VOLTS);
                    shooterConveyance.setVoltage(
                        ShooterConveyanceConstants.shooterConveyanceMotorsSpeedVolts);
                  } else {
                    conveyance.stop();
                    shooterConveyance.stop();
                  }
                },
                conveyance,
                shooterConveyance)
            .beforeStarting(() -> readyDebouncer.calculate(false))
            .finallyDo(
                () -> {
                  conveyance.stop();
                  shooterConveyance.stop();
                  readyDebouncer.calculate(false);
                  SmartDashboard.putBoolean("Shooter/IsFeeding", false);
                }),
        new WaitUntilCommand(() -> shooter.isAtTarget() && hood.isAtTarget())
            .andThen(new AgitateIntakeCMD(intake)));
  }
}