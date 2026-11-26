// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Direction;
import frc.lib.util.AdaptiveDriverController;
import frc.lib.util.MapFiltering.FieldGridLoader;
import frc.lib.util.MapFiltering.GridMap;
import frc.robot.commands.Automations.IntakeAutomation;
import frc.robot.commands.Automations.OutakeAutomation;
import frc.robot.commands.Automations.ShooterAutomation;
import frc.robot.commands.Conveyance.BallsToIntakeCMD;
import frc.robot.commands.Conveyance.BallsToThroatCMD;
import frc.robot.commands.Hood.HoodCMD;
import frc.robot.commands.IntakeExtender.CloseIntakeCMD;
import frc.robot.commands.IntakeExtender.OpenIntakeCMD;
import frc.robot.commands.IntakeRoller.IntakeBallRollerCMD;
import frc.robot.commands.IntakeRoller.OutakeBallRollerCMD;
import frc.robot.commands.Shooter.ShooterCMD;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Coneveyance.ConveyanceSUB;
import frc.robot.subsystems.Hood.HoodSUB;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;
import frc.robot.subsystems.IntakeRoller.IntakeRollerSUB;
import frc.robot.subsystems.Shooter.ShooterSUB;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;
import frc.robot.subsystems.Vision.LimelightSub;
import frc.robot.subsystems.Vision.PoseEstimator;
import frc.robot.subsystems.Vision.VisionConstants.CameraConstants;
import frc.robot.subsystems.Vision.AlignToPoseSub;

public class RobotContainer {
    
    private double MaxSpeed = 1.0 * TunerConstants.kSpeedAt12Volts.in(MetersPerSecond);
    
    // ------------------ Controllers ------------------ //

    private final AdaptiveDriverController driver =  new AdaptiveDriverController();
    private final CommandXboxController operator = new CommandXboxController(Constants.kOperatorControllerPort);


    // ------------------ Vision ------------------ //

    public final PoseEstimator poseEstimator = new PoseEstimator();
    public final CommandSwerveDrivetrain s_Swerve = TunerConstants.createDrivetrain(poseEstimator);
    public final Telemetry telemetry = new Telemetry(MaxSpeed);
    public final LimelightSub limelight = new LimelightSub(CameraConstants.limelight3name);
    public final LimelightSub limelight2 = new LimelightSub(CameraConstants.limelight4name);
    public final AlignToPoseSub AlignToPoseSub = new AlignToPoseSub();


    // ------------------ Subsystems ------------------ //

    private final HoodSUB hooder = new HoodSUB(); 
    private final ShooterSUB shooter = new ShooterSUB();
    private final ShooterConveyanceSUB shooterConveyance = new ShooterConveyanceSUB();
    private final ConveyanceSUB conveyance = new ConveyanceSUB();
    private final IntakeSUB intake = new IntakeSUB();
    private final IntakeRollerSUB intakeRoller = new IntakeRollerSUB();


    // ------------------ Command ------------------ //

    private final HoodCMD hood = new HoodCMD(hooder);
    private final ShooterCMD shoot = new ShooterCMD(shooter);
    private final OpenIntakeCMD openIntake = new OpenIntakeCMD(intake);
    private final CloseIntakeCMD closeIntake = new CloseIntakeCMD(intake);
    private final BallsToThroatCMD ballsToThroat = new BallsToThroatCMD(conveyance);
    private final BallsToIntakeCMD ballsToIntake = new BallsToIntakeCMD(conveyance);
   

    public final GridMap fieldGrid;


    // ------------------ Automations ------------------ //

    private final ShooterAutomation shooterAutomation = new ShooterAutomation(shooter, hooder, conveyance, shooterConveyance);
    private final IntakeAutomation intakeAutomation = new IntakeAutomation(intake, intakeRoller);
    private final OutakeAutomation outakeAutomation = new OutakeAutomation(intake, intakeRoller, conveyance);


    // ------------------ Swarve ------------------ //
    
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond);

    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) 
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); 
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();

    private final Telemetry logger = new Telemetry(MaxSpeed);

    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain(poseEstimator);



    public RobotContainer() {

        fieldGrid = FieldGridLoader.load("FieldGrid.json");

        poseEstimator.addLimelight(limelight);
        poseEstimator.addLimelight(limelight2);
        configureBindings();
    }

    private void configureBindings() {
        configsDriver();
        configureOperator();
    }

    private void configsDriver() {
        drivetrain.setDefaultCommand(
            drivetrain.applyRequest(() ->
                drive.withVelocityX(-driver.getLeftYDriver() * MaxSpeed) 
                    .withVelocityY(-driver.getLeftXDriver() * MaxSpeed) 
                    .withRotationalRate(-driver.getRightXYDriver() * MaxAngularRate) 
            )
        );

        

        final var idle = new SwerveRequest.Idle();
        RobotModeTriggers.disabled().whileTrue(
            drivetrain.applyRequest(() -> idle).ignoringDisable(true)
        );


        driver.aButton().whileTrue(drivetrain.applyRequest(() -> brake));
        driver.bButton().whileTrue(drivetrain.applyRequest(() ->
            point.withModuleDirection(new Rotation2d(-driver.getLeftYDriver(), -driver.getLeftXDriver()))
        ));

        driver.backButton().and(driver.yButton()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward));
        driver.backButton().and(driver.xButton()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse));
        driver.startButton().and(driver.yButton()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward));
        driver.startButton().and(driver.xButton()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse));

        driver.leftBumperButton().onTrue(drivetrain.runOnce(drivetrain::seedFieldCentric));
        drivetrain.registerTelemetry(logger::telemeterize);

        
    }

    private void configureOperator() {
        operator.y().whileTrue(hood);

        operator.a().whileTrue(shoot);

        operator.x().whileTrue(ballsToThroat);
        operator.b().whileTrue(ballsToIntake);

        operator.rightBumper().whileTrue(intakeAutomation);
        operator.leftBumper().whileTrue(outakeAutomation);
        operator.leftTrigger().whileTrue(shooterAutomation);
        
        operator.povUp().whileTrue(openIntake);
        operator.povDown().whileTrue(closeIntake);

    }


    public Command getAutonomousCommand() {
        return null;
    }
}
