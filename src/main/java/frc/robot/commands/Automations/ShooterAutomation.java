package frc.robot.commands.Automations;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.filter.Debouncer.DebounceType;
import edu.wpi.first.wpilibj.Timer;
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
import frc.robot.subsystems.Vision.AlignToPoseSub;
import java.util.concurrent.atomic.AtomicBoolean;

public class ShooterAutomation extends ParallelCommandGroup {
  private static final double kAlignTimeoutSeconds = 1.2;

  public ShooterAutomation(
      ShooterSUB shooter,
      HoodSUB hood,
      ConveyanceSUB conveyance,
      ShooterConveyanceSUB shooterConveyance,
      IntakeSUB intake,
      CommandSwerveDrivetrain drivetrain,
      AlignToPoseSub alignToPoseSub) {

    Debouncer readyDebouncer = new Debouncer(0.08, DebounceType.kRising);
    AtomicBoolean isFeeding = new AtomicBoolean(false);
    Timer alignTimeoutTimer = new Timer();

    addCommands(
        new ShooterCMD(shooter, drivetrain),
        new HoodCMD(hood, drivetrain),
        Commands.run(
                () -> {
                  boolean isAligned =
                      alignToPoseSub.isAlignedToHub(drivetrain.getPose())
                          || alignTimeoutTimer.hasElapsed(kAlignTimeoutSeconds);
                  SmartDashboard.putBoolean("Shooter/IsAligned", isAligned);

                  if (readyDebouncer.calculate(
                      shooter.isAtTarget() && hood.isAtTarget() && isAligned)) {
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
                  alignTimeoutTimer.restart();
                })
            .finallyDo(
                () -> {
                  conveyance.stop();
                  shooterConveyance.stop();
                  isFeeding.set(false);
                  readyDebouncer.calculate(false);
                  alignTimeoutTimer.stop();
                  SmartDashboard.putBoolean("Shooter/IsFeeding", false);
                  SmartDashboard.putBoolean("Shooter/IsAligned", false);
                }),
        new WaitUntilCommand(isFeeding::get).andThen(new AgitateIntakeCMD(intake)));
  }
}