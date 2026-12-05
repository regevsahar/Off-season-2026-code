package frc.robot.subsystems.IntakeExtender;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class IntakeSUB extends SubsystemBase {

  private TalonFX intakeMotor;

  private DutyCycleOut dutyCycleControl = new DutyCycleOut(0);
  private PositionVoltage positionControl = new PositionVoltage(0);

  public IntakeSUB() {
    intakeMotor =
        new TalonFX(IntakeConstants.INTAKE_MOTOR_PORT, new CANBus(Constants.CanivoreName));

    configureTalonFX();
    resetPosition();
    setTargetPosition(IntakeConstants.closeTargetPosition);
  }

  private void configureTalonFX() {
    TalonFXConfiguration talonFXConfig = new TalonFXConfiguration();

    talonFXConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    talonFXConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

    talonFXConfig.Slot0.kP = IntakeConstants.kIntakeP.get();
    talonFXConfig.Slot0.kI = IntakeConstants.kIntakeI.get();
    talonFXConfig.Slot0.kD = IntakeConstants.kIntakeD.get();
    talonFXConfig.Slot0.kS = IntakeConstants.kIntakeS.get();
    talonFXConfig.Slot0.kV = IntakeConstants.kIntakeV.get();
    talonFXConfig.Slot0.kA = IntakeConstants.kIntakeA.get();

    double maxVolts = Math.abs(IntakeConstants.kIntakeMaxVolts.get());
    talonFXConfig.Voltage.PeakForwardVoltage = maxVolts;
    talonFXConfig.Voltage.PeakReverseVoltage = -maxVolts;

    talonFXConfig.CurrentLimits.SupplyCurrentLimit = 30.0;
    talonFXConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    talonFXConfig.CurrentLimits.StatorCurrentLimit = 50.0;
    talonFXConfig.CurrentLimits.StatorCurrentLimitEnable = true;

    for (int i = 0; i < 5; i++) {
      StatusCode status = intakeMotor.getConfigurator().apply(talonFXConfig);
      if (status.isOK()) {
        return;
      }
    }
  }

  public void resetPosition() {
    intakeMotor.setPosition(0);
  }

  public void setSpeed(double speed) {
    intakeMotor.setControl(dutyCycleControl.withOutput(speed));
  }

  public void setTargetPosition(double target) {
    intakeMotor.setControl(positionControl.withPosition(target));
  }

  public double getCurrentPosition() {
    return intakeMotor.getPosition().getValueAsDouble();
  }

  public boolean isAtTargetPosition(double target) {
    double error = Math.abs(target - getCurrentPosition());
    return error < IntakeConstants.kTolerance;
  }

  public boolean isStalling() {
    return intakeMotor.getStatorCurrent().getValueAsDouble() > IntakeConstants.kIntakeStallThreshold;
  }

  public void stop() {
    intakeMotor.stopMotor();
  }

  @Override
  public void periodic() {
    if (IntakeConstants.kIntakeP.hasChanged()
        || IntakeConstants.kIntakeI.hasChanged()
        || IntakeConstants.kIntakeD.hasChanged()
        || IntakeConstants.kIntakeS.hasChanged()
        || IntakeConstants.kIntakeA.hasChanged()
        || IntakeConstants.kIntakeV.hasChanged()
        || IntakeConstants.kIntakeMaxVolts.hasChanged()) {
      configureTalonFX();
    }

    SmartDashboard.putNumber("Intake/currentPosition", getCurrentPosition());
    SmartDashboard.putBoolean(
        "Intake/isAtOpenTarget", isAtTargetPosition(IntakeConstants.openTargetPosition));
    SmartDashboard.putBoolean(
        "Intake/isAtCloseTarget", isAtTargetPosition(IntakeConstants.closeTargetPosition));
  }
}