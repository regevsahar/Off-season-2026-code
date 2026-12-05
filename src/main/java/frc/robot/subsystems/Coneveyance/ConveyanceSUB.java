package frc.robot.subsystems.Coneveyance;

import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ConveyanceSUB extends SubsystemBase {
  private final TalonFX conveyanceMotor;

  private VoltageOut voltageOutControl = new VoltageOut(0);

  public ConveyanceSUB() {
    conveyanceMotor = new TalonFX(ConveyanceConstants.CONVEYANCE_MOTOR_ID, Constants.CanivoreName);

    CurrentLimitsConfigs currentLimits = new CurrentLimitsConfigs();
    currentLimits.SupplyCurrentLimit = 30.0;
    currentLimits.SupplyCurrentLimitEnable = true;
    currentLimits.StatorCurrentLimit = 60.0;
    currentLimits.StatorCurrentLimitEnable = true;

    for (int i = 0; i < 5; i++) {
      StatusCode status = conveyanceMotor.getConfigurator().apply(currentLimits);
      if (status.isOK()) {
        break;
      }
    }
  }

  public void setSpeed(double speedVolts) {
    conveyanceMotor.setControl(voltageOutControl.withOutput(speedVolts));
  }

  public void ballsToThroat(double forwardSpeedVolts) {
    conveyanceMotor.setControl(voltageOutControl.withOutput(forwardSpeedVolts));
  }

  public void ballsToIntake(double forwardSpeedVolts) {
    conveyanceMotor.setControl(voltageOutControl.withOutput(forwardSpeedVolts * -1));
  }

  public void stop() {
    conveyanceMotor.stopMotor();
  }

  @Override
  public void periodic() {}
}