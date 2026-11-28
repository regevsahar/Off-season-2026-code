package frc.robot.subsystems.Shooter;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import frc.lib.util.TunableNumber;

public final class ShooterConstants {
    
    public static final InterpolatingDoubleTreeMap DISTANCE_TO_RPM_MAP = new InterpolatingDoubleTreeMap();

    static {
        // distance -> rpm
        DISTANCE_TO_RPM_MAP.put(1.0, 0.0);
        DISTANCE_TO_RPM_MAP.put(1.5, 0.0);
        DISTANCE_TO_RPM_MAP.put(2.0, 0.0);
        DISTANCE_TO_RPM_MAP.put(2.5, 0.0);
        DISTANCE_TO_RPM_MAP.put(3.0, 0.0);
        DISTANCE_TO_RPM_MAP.put(3.5, 0.0);
        DISTANCE_TO_RPM_MAP.put(4.0, 0.0);
        DISTANCE_TO_RPM_MAP.put(4.5, 0.0);
        DISTANCE_TO_RPM_MAP.put(5.0, 0.0);
    }


    public final static int RIGHT_MASTER_MOTOR_PORT = 17;
    public final static int RIGHT_SLAVE_MOTOR_PORT = 16;
    public final static int LEFT_SLAVE_MOTOR_PORT = 3;
    public final static TunableNumber targetRpm = new TunableNumber("targetRpm", 0.0);
    public final static TunableNumber kShooterP = new TunableNumber("Shooter/Real/kP", 0.1);
    public final static TunableNumber kShooterI = new TunableNumber("Shooter/Real/kI", 0.0);
    public final static TunableNumber kShooterD = new TunableNumber("Shooter/Real/kD", 0.02);
    public final static TunableNumber kShooterS = new TunableNumber("Shooter/Real/kS", 0.25997);
    public final static TunableNumber kShooterA = new TunableNumber("Shooter/Real/kA", 0.12497);
    public final static TunableNumber kShooterV = new TunableNumber("Shooter/Real/kV", 0.0073799);

    public static final double kRpmTolerance = 200;
}
