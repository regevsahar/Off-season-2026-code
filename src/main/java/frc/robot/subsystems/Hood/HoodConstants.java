package frc.robot.subsystems.Hood;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import frc.lib.util.TunableNumber;

public class HoodConstants {
    public final static int HOOD_MOTOR_PORT = 2;
    public static final double MIN_ARC = 30;
    public static final double MAX_ARC = 82;
    public static final TunableNumber manualTargetArc = new TunableNumber("Hood/ManualTargetArc", 30.0);
    public static final TunableNumber kHoodP = new TunableNumber("Hood/Real/kP", 19.5);
    public static final TunableNumber kHoodI = new TunableNumber("Hood/Real/kI", 0.1);
    public static final TunableNumber kHoodD = new TunableNumber("Hood/Real/kD", 0.33);
    public static final TunableNumber kHoodS = new TunableNumber("Hood/Real/kS", 0.0);
    public static final TunableNumber kHoodV = new TunableNumber("Hood/Real/kV", 0.0);
    public static final TunableNumber kHoodA = new TunableNumber("Hood/Real/kA", 0.0);
    public static final double kHoodStallThreshold = 40.0;

    public static final double kArcTolerance = 1.5;

    public static final InterpolatingDoubleTreeMap DISTANCE_TO_ARC_MAP =
      new InterpolatingDoubleTreeMap();

    static {
        // Distance->Angle
        DISTANCE_TO_ARC_MAP.put(1.0, 30.0);
        DISTANCE_TO_ARC_MAP.put(1.5, 35.0);
        DISTANCE_TO_ARC_MAP.put(2.0, 40.0);
        DISTANCE_TO_ARC_MAP.put(2.5, 52.0);
        DISTANCE_TO_ARC_MAP.put(3.0, 60.0);
        DISTANCE_TO_ARC_MAP.put(3.5, 67.0);
        DISTANCE_TO_ARC_MAP.put(4.0, 70.0);
        DISTANCE_TO_ARC_MAP.put(4.5, 70.0);
        DISTANCE_TO_ARC_MAP.put(5.0, 75.0);
    }
}
