package frc.robot.commands.ShooterConveyance;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceConstants;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;

public class ShooterConveyanceCMD extends Command {
  private ShooterConveyanceSUB shooterConveyance = new ShooterConveyanceSUB(); 

  public ShooterConveyanceCMD(ShooterConveyanceSUB shooterConveyance) {
    this.shooterConveyance = shooterConveyance;
    addRequirements(shooterConveyance);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    shooterConveyance.setVoltage(ShooterConveyanceConstants.shooterConveyanceMotorsSpeed);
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
