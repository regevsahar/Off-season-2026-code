package frc.robot.subsystems.Shooter;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import frc.lib.util.TunableNumber;

public final class ShooterConstants {
    
    public static final InterpolatingDoubleTreeMap DISTANCE_TO_RPM_MAP = new InterpolatingDoubleTreeMap();

    static {
        // distance -> rpm
        DISTANCE_TO_RPM_MAP.put(1.5, 2300.0);
        DISTANCE_TO_RPM_MAP.put(2.0, 2400.0);
        DISTANCE_TO_RPM_MAP.put(2.5, 2530.0);
        DISTANCE_TO_RPM_MAP.put(3.0, 2800.0);
        DISTANCE_TO_RPM_MAP.put(3.5, 3300.0);
        DISTANCE_TO_RPM_MAP.put(4.0, 3575.0);
        DISTANCE_TO_RPM_MAP.put(4.5, 3775.0);
        DISTANCE_TO_RPM_MAP.put(5.0, 3900.0);
    }


    public final static int RIGHT_MASTER_MOTOR_PORT = 17;
    public final static int RIGHT_SLAVE_MOTOR_PORT = 16;
    public final static int LEFT_SLAVE_MOTOR_PORT = 3;
    public final static TunableNumber manualTargetRpm = new TunableNumber("Shooter/ManualTargetRpm", 0.0);
    public final static TunableNumber kBackupFixedRpm = new TunableNumber("Shooter/BackupFixedRpm", 3300.0);
    public final static TunableNumber kShooterP = new TunableNumber("Shooter/Real/kP", 0.105);
    public final static TunableNumber kShooterI = new TunableNumber("Shooter/Real/kI", 0.0);
    public final static TunableNumber kShooterD = new TunableNumber("Shooter/Real/kD", 0.0);
    public final static TunableNumber kShooterS = new TunableNumber("Shooter/Real/kS", 0.14);
    public final static TunableNumber kShooterA = new TunableNumber("Shooter/Real/kA", 0.03);
    public final static TunableNumber kShooterV = new TunableNumber("Shooter/Real/kV", 0.125);

    public static final double kRpmTolerance = 200;
}
