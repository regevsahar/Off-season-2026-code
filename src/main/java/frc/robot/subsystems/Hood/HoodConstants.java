package frc.robot.subsystems.Hood;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;
import frc.lib.util.TunableNumber;

public class HoodConstants {

    public static final InterpolatingDoubleTreeMap DISTANCE_TO_ARC_MAP = new InterpolatingDoubleTreeMap();

    static {
        // distance -> arc
        DISTANCE_TO_ARC_MAP.put(1.0, 30.0);
        DISTANCE_TO_ARC_MAP.put(1.5, 30.0);
        DISTANCE_TO_ARC_MAP.put(2.0, 30.0);
        DISTANCE_TO_ARC_MAP.put(2.5, 30.0);
        DISTANCE_TO_ARC_MAP.put(3.0, 30.0);
        DISTANCE_TO_ARC_MAP.put(3.5, 30.0);
        DISTANCE_TO_ARC_MAP.put(4.0, 30.0);
        DISTANCE_TO_ARC_MAP.put(4.5, 30.0);
        DISTANCE_TO_ARC_MAP.put(5.0, 30.0);
    }


    public final static int HOOD_MOTOR_PORT = 2;
    public final static TunableNumber targetArc = new TunableNumber("targetArc", 30.0); // start: 30, end: 82
    public static final TunableNumber kHoodP = new TunableNumber("Shooter/Real/kP", 19.5);
    public static final TunableNumber kHoodI = new TunableNumber("Shooter/Real/kI", 0.1);
    public static final TunableNumber kHoodD = new TunableNumber("Shooter/Real/kD", 0.33);
    public static final TunableNumber kHoodS = new TunableNumber("Shooter/Real/kS", 0.0);
    public static final TunableNumber kHoodV = new TunableNumber("Shooter/Real/kV", 0.0);
    public static final TunableNumber kHoodA = new TunableNumber("Shooter/Real/kA", 0.0);
    public static final double kHoodStallThreshold = 40.0;

    public static final double kArcTolerance = 3;
}
