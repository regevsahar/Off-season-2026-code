package frc.robot.commands.Automations;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.filter.Debouncer.DebounceType;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitUntilCommand;
import frc.robot.commands.Hood.HoodInterpolationTestCMD;
import frc.robot.commands.IntakeExtender.AgitateIntakeCMD;
import frc.robot.commands.Shooter.ShooterInterpolationTestCMD;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Coneveyance.ConveyanceConstants;
import frc.robot.subsystems.Coneveyance.ConveyanceSUB;
import frc.robot.subsystems.Hood.HoodSUB;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;
import frc.robot.subsystems.Shooter.ShooterSUB;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceConstants;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;
import java.util.concurrent.atomic.AtomicBoolean;

public class InterpolationTestAutomation extends ParallelCommandGroup {
  public InterpolationTestAutomation(
      ShooterSUB shooter,
      HoodSUB hood,
      ConveyanceSUB conveyance,
      ShooterConveyanceSUB shooterConveyance,
      IntakeSUB intake,
      CommandSwerveDrivetrain drivetrain) {

    Debouncer readyDebouncer = new Debouncer(0.08, DebounceType.kRising);
    AtomicBoolean isFeeding = new AtomicBoolean(false);

    addCommands(
        new ShooterInterpolationTestCMD(shooter),
        new HoodInterpolationTestCMD(hood),
        Commands.run(
                () -> {
                  if (readyDebouncer.calculate(shooter.isAtTarget() && hood.isAtTarget())) {
                    isFeeding.set(true);
                  }
                  boolean feeding = isFeeding.get();
                  SmartDashboard.putBoolean("Shooter/IsFeeding", feeding);

                  if (feeding) {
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
            .beforeStarting(
                () -> {
                  isFeeding.set(false);
                  readyDebouncer.calculate(false);
                })
            .finallyDo(
                () -> {
                  conveyance.stop();
                  shooterConveyance.stop();
                  isFeeding.set(false);
                  readyDebouncer.calculate(false);
                  SmartDashboard.putBoolean("Shooter/IsFeeding", false);
                }),
        new WaitUntilCommand(() -> shooter.isAtTarget() && hood.isAtTarget())
            .andThen(new AgitateIntakeCMD(intake)));
  }
}