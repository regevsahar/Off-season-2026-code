package frc.robot.subsystems.IntakeRoller;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class IntakeRollerSUB extends SubsystemBase {
  private final TalonFX intakeRollerMotor;

  private DutyCycleOut dutyCycleControl = new DutyCycleOut(0);

  public IntakeRollerSUB() {
    intakeRollerMotor = 
      new TalonFX(IntakeRollerConstants.INTAKE_ROLLER_MOTOR, new CANBus(Constants.CanivoreName));
  }

  public void setSpeed(double speed) {
    intakeRollerMotor.setControl(dutyCycleControl.withOutput(speed));
  }

  public void setOppositeSpeed(double speed) {
    intakeRollerMotor.setControl(dutyCycleControl.withOutput(-speed));
  }

  public void stop() {
    intakeRollerMotor.stopMotor();
  } 

  @Override
  public void periodic() {
  }
}
