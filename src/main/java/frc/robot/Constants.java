package frc.robot;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;

public final class Constants {
    public static final String CanivoreName = "CanivoreMB";

    public static final int kDriverControllerPort = 0;
    public static final int kOperatorControllerPort = 1;

    public static final class SwerveConstants {
        public static final double trackWidth = 0.56;//TODO:Must be update
        public static final double wheelBase = 0.56;//TODO:Must be update
        
        public static final SwerveDriveKinematics swerveKinematics =
        new SwerveDriveKinematics(
            new Translation2d(wheelBase / 2.0, trackWidth / 2.0),
            new Translation2d(wheelBase / 2.0, -trackWidth / 2.0),
            new Translation2d(-wheelBase / 2.0, trackWidth / 2.0),
            new Translation2d(-wheelBase / 2.0, -trackWidth / 2.0));

    }
}
