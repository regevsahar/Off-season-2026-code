package frc.robot.commands.ShooterConveyance;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceConstants;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;

public class ShooterConveyanceCMD extends Command {
  private ShooterConveyanceSUB shooterConveyance; 

  public ShooterConveyanceCMD(ShooterConveyanceSUB shooterConveyance) {
    this.shooterConveyance = shooterConveyance;
    addRequirements(shooterConveyance);
  }

  @Override
  public void initialize() {
    System.out.println("ShooterConveyance - ShooterConveyanceCMD, is starting");
  }

  @Override
  public void execute() {
    shooterConveyance.setVoltage(ShooterConveyanceConstants.shooterConveyanceMotorsSpeedVolts);
  }

  @Override
  public void end(boolean interrupted) {
    shooterConveyance.stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
