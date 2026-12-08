package frc.robot.subsystems.IntakeExtender;

import frc.lib.util.TunableNumber;

public final class IntakeConstants {
    public static final int INTAKE_MOTOR_PORT = 10;

    public static final TunableNumber kIntakeP = new TunableNumber("Intake/Real/kP", 1.62);
    public static final TunableNumber kIntakeI = new TunableNumber("Intake/Real/kI", 0.02);
    public static final TunableNumber kIntakeD = new TunableNumber("Intake/Real/kD", 0.0);
    public static final TunableNumber kIntakeS = new TunableNumber("Intake/Real/kS", 0.0);
    public static final TunableNumber kIntakeA = new TunableNumber("Intake/Real/kA", 0.0);
    public static final TunableNumber kIntakeV = new TunableNumber("Intake/Real/kV", 0.0);
    public static final TunableNumber kIntakeMaxVolts = new TunableNumber("Intake/Real/MaxVolts", 4.0);

    public static final double closeTargetPosition = 0.0;
    public static final double openTargetPosition = 5.0;

    public static final double agitateOpenPosition = 3.5;
    public static final double agitateClosePosition = 2.2;
    public static final double agitateStepTimeSeconds = 0.25;

    public static final double kIntakeStallThreshold = 40.0;
    public static final double kTolerance = 0.05;
}