package frc.robot.subsystems.ShooterConeyance;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.lib.util.TunableNumber;
import frc.robot.Constants;

public class ShooterConveyanceSUB extends SubsystemBase {
  private final TalonFX shooterConveyanceMasterMotor;
  private final TalonFX shooterConveyanceSlaveMotor;

  private VoltageOut voltageOutControl = new VoltageOut(0);
  

  public ShooterConveyanceSUB() {
    shooterConveyanceMasterMotor = 
      new TalonFX(ShooterConveyanceConstants.SHOOTER_CONVEYANCE_MASTER_MOTOR_PORT, new CANBus(Constants.CanivoreName));
    shooterConveyanceSlaveMotor = 
      new TalonFX(ShooterConveyanceConstants.SHOOTER_CONVEYANCE_SLAVE_MOTOR_PORT, new CANBus(Constants.CanivoreName));
    
    shooterConveyanceSlaveMotor.setControl(
      new Follower(ShooterConveyanceConstants.SHOOTER_CONVEYANCE_MASTER_MOTOR_PORT, MotorAlignmentValue.Aligned)
    );
  }

  public void configMotors() {
    TalonFXConfiguration talonFXConfig = new TalonFXConfiguration();

    talonFXConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

    StatusCode statusMaster = shooterConveyanceMasterMotor.getConfigurator().apply(talonFXConfig);
    StatusCode statusSlave = shooterConveyanceSlaveMotor.getConfigurator().apply(talonFXConfig);

    if (statusMaster.isOK() && statusSlave.isOK()) {
      return;
    }
  }

  public void setVoltage(double shooterconveyancemotorsspeedvolts) {
    shooterConveyanceMasterMotor.setControl(voltageOutControl.withOutput(shooterconveyancemotorsspeedvolts));
  }

  public void stop() {
    shooterConveyanceMasterMotor.stopMotor();
  }

  @Override
  public void periodic() {
    
  }
}
