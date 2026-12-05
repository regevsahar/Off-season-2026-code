package frc.robot.subsystems.Shooter;

import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.SignalLogger;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.Constants;

public class ShooterSUB extends SubsystemBase {
  private final DutyCycleOut dutyCycleControl = new DutyCycleOut(0);
  private final VelocityVoltage velocityControl = new VelocityVoltage(0);
  private final VoltageOut voltageControl = new VoltageOut(0);
  private final SysIdRoutine m_sysIdRoutine;
  private double targetRpm = 0.0;

  private final TalonFX rightMasterMotor;
  private final TalonFX rightSlaveMotor;
  private final TalonFX leftMotorSlave;

  public ShooterSUB() {
    rightMasterMotor =
        new TalonFX(ShooterConstants.RIGHT_MASTER_MOTOR_PORT, new CANBus(Constants.CanivoreName));
    rightSlaveMotor =
        new TalonFX(ShooterConstants.RIGHT_SLAVE_MOTOR_PORT, new CANBus(Constants.CanivoreName));
    leftMotorSlave =
        new TalonFX(ShooterConstants.LEFT_SLAVE_MOTOR_PORT, new CANBus(Constants.CanivoreName));

    configMotors();

    leftMotorSlave.setControl(
        new Follower(ShooterConstants.RIGHT_MASTER_MOTOR_PORT, MotorAlignmentValue.Opposed));

    rightSlaveMotor.setControl(
        new Follower(ShooterConstants.RIGHT_MASTER_MOTOR_PORT, MotorAlignmentValue.Aligned));

    m_sysIdRoutine =
        new SysIdRoutine(
            new SysIdRoutine.Config(
                null,
                Volts.of(6),
                null,
                (state) -> SignalLogger.writeString("SysIdShooter_State", state.toString())),
            new SysIdRoutine.Mechanism(
                (volts) -> rightMasterMotor.setControl(voltageControl.withOutput(volts.in(Volts))),
                null,
                this));
  }

  public void configMotors() {
    TalonFXConfiguration talonFXConfig = new TalonFXConfiguration();

    talonFXConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    talonFXConfig.Slot0.kP = ShooterConstants.kShooterP.get();
    talonFXConfig.Slot0.kI = ShooterConstants.kShooterI.get();
    talonFXConfig.Slot0.kD = ShooterConstants.kShooterD.get();
    talonFXConfig.Slot0.kS = ShooterConstants.kShooterS.get();
    talonFXConfig.Slot0.kA = ShooterConstants.kShooterA.get();
    talonFXConfig.Slot0.kV = ShooterConstants.kShooterV.get();

    talonFXConfig.CurrentLimits.SupplyCurrentLimit = 40.0;
    talonFXConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    talonFXConfig.CurrentLimits.StatorCurrentLimit = 80.0;
    talonFXConfig.CurrentLimits.StatorCurrentLimitEnable = true;

    for (int i = 0; i < 5; i++) {
      StatusCode statusMaster = rightMasterMotor.getConfigurator().apply(talonFXConfig);
      StatusCode statusRightSlave = rightSlaveMotor.getConfigurator().apply(talonFXConfig);
      StatusCode statusLeftSlave = leftMotorSlave.getConfigurator().apply(talonFXConfig);

      if (statusMaster.isOK() && statusRightSlave.isOK() && statusLeftSlave.isOK()) {
        return;
      }
    }
  }

  public Command sysIdQuasistatic(SysIdRoutine.Direction direction) {
    return m_sysIdRoutine.quasistatic(direction);
  }

  public Command sysIdDynamic(SysIdRoutine.Direction direction) {
    return m_sysIdRoutine.dynamic(direction);
  }

  public void setSpeed(double speed) {
    rightMasterMotor.setControl(dutyCycleControl.withOutput(speed));
  }

  public void setTargetRpm(double rpmRotations) {
    this.targetRpm = rpmRotations;
    rightMasterMotor.setControl(velocityControl.withVelocity(targetRpm / 60));
  }

  public void setTargetByDistance(double distanceMeters) {
    double calculatedRpm = ShooterConstants.DISTANCE_TO_RPM_MAP.get(distanceMeters);
    setTargetRpm(calculatedRpm);
  }

  public double getCurrentRpm() {
    return rightMasterMotor.getVelocity().getValueAsDouble() * 60;
  }

  public boolean isAtTarget() {
    return targetRpm > 0 && Math.abs(targetRpm - getCurrentRpm()) < ShooterConstants.kRpmTolerance;
  }

  public void resetRpm() {
    rightMasterMotor.setPosition(0);
  }

  public void stop() {
    targetRpm = 0.0;
    rightMasterMotor.setControl(dutyCycleControl.withOutput(0));
  }

  @Override
  public void periodic() {
    if (ShooterConstants.kShooterP.hasChanged()
        || ShooterConstants.kShooterI.hasChanged()
        || ShooterConstants.kShooterD.hasChanged()
        || ShooterConstants.kShooterS.hasChanged()
        || ShooterConstants.kShooterV.hasChanged()
        || ShooterConstants.kShooterA.hasChanged()) {
      configMotors();
    }

    SmartDashboard.putNumber("Shooter/RPM", getCurrentRpm());
    SmartDashboard.putNumber("Shooter/TargetRPM", targetRpm);
    SmartDashboard.putBoolean("Shooter/isTarget", isAtTarget());
  }
}