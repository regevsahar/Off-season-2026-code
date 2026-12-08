// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import frc.lib.util.AdaptiveDriverController;
import frc.lib.util.MapFiltering.FieldGridLoader;
import frc.lib.util.MapFiltering.GridMap;
import frc.robot.commands.Automations.IntakeAutomation;
import frc.robot.commands.Automations.InterpolationTestAutomation;
import frc.robot.commands.Automations.OutakeAutomation;
import frc.robot.commands.Automations.ShooterAutomation;
import frc.robot.commands.Conveyance.BallsToIntakeCMD;
import frc.robot.commands.Conveyance.BallsToThroatCMD;
import frc.robot.commands.Hood.HoodCMD;
import frc.robot.commands.Hood.HoodInterpolationTestCMD;
import frc.robot.commands.IntakeExtender.CloseIntakeCMD;
import frc.robot.commands.IntakeExtender.OpenIntakeCMD;
import frc.robot.commands.IntakeRoller.IntakeBallRollerCMD;
import frc.robot.commands.IntakeRoller.OutakeBallRollerCMD;
import frc.robot.commands.Shooter.ShooterCMD;
import frc.robot.commands.Shooter.ShooterInterpolationTestCMD;
import frc.robot.commands.Vision.AlignToHubCMD;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.subsystems.Coneveyance.ConveyanceSUB;
import frc.robot.subsystems.Hood.HoodSUB;
import frc.robot.subsystems.IntakeExtender.IntakeSUB;
import frc.robot.subsystems.IntakeRoller.IntakeRollerSUB;
import frc.robot.subsystems.Shooter.ShooterSUB;
import frc.robot.subsystems.ShooterConeyance.ShooterConveyanceSUB;
import frc.robot.subsystems.Vision.AlignToPoseSub;
import frc.robot.subsystems.Vision.VisionConstants.CameraConstants;
import frc.robot.subsystems.Vision.VisionSub;
import frc.robot.commands.Automations.BackupShooterAutomation;

public class RobotContainer {

    private double MaxSpeed = 1.0 * TunerConstants.kSpeedAt12Volts.in(MetersPerSecond);
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond);

    // ------------------ Swerve ------------------ //

    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1)
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage);
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();

    private final Telemetry logger = new Telemetry(MaxSpeed);

    public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();

    // ------------------ Controllers ------------------ //

    private final AdaptiveDriverController driver = new AdaptiveDriverController();
    private final CommandPS5Controller operator = new CommandPS5Controller(Constants.kOperatorControllerPort);

    // ------------------ Vision ------------------ //

    public final VisionSub vision = new VisionSub(CameraConstants.limelight4name, drivetrain);
    public final AlignToPoseSub AlignToPoseSub = new AlignToPoseSub();

    // ------------------ Subsystems ------------------ //

    private final HoodSUB hooder = new HoodSUB();
    private final ShooterSUB shooter = new ShooterSUB();
    private final ShooterConveyanceSUB shooterConveyance = new ShooterConveyanceSUB();
    private final ConveyanceSUB conveyance = new ConveyanceSUB();
    private final IntakeSUB intake = new IntakeSUB();
    private final IntakeRollerSUB intakeRoller = new IntakeRollerSUB();

    // ------------------ Commands ------------------ //

    private final HoodCMD hood = new HoodCMD(hooder, drivetrain);
    private final HoodInterpolationTestCMD hoodTest = new HoodInterpolationTestCMD(hooder);
    private final ShooterCMD shoot = new ShooterCMD(shooter, drivetrain);
    private final ShooterInterpolationTestCMD shooterTest = new ShooterInterpolationTestCMD(shooter);
    private final OpenIntakeCMD openIntake = new OpenIntakeCMD(intake);
    private final CloseIntakeCMD closeIntake = new CloseIntakeCMD(intake);
    private final IntakeBallRollerCMD intakeBalls = new IntakeBallRollerCMD(intakeRoller);
    private final OutakeBallRollerCMD outakeBalls = new OutakeBallRollerCMD(intakeRoller);
    private final BallsToThroatCMD ballsToThroat = new BallsToThroatCMD(conveyance);
    private final BallsToIntakeCMD ballsToIntake = new BallsToIntakeCMD(conveyance);
    private final AlignToHubCMD alignToHub = new AlignToHubCMD(drivetrain, AlignToPoseSub);

    public final GridMap fieldGrid;

    private final SendableChooser<Command> autoChooser;

    // ------------------ Automations ------------------ //

    private final ShooterAutomation shooterAutomation =
        new ShooterAutomation(
            shooter, hooder, conveyance, shooterConveyance, intake, drivetrain, AlignToPoseSub);
    private final IntakeAutomation intakeAutomation = new IntakeAutomation(intake, intakeRoller);
    private final OutakeAutomation outakeAutomation = new OutakeAutomation(intake, intakeRoller, conveyance);
    private final InterpolationTestAutomation interpolationTestAutomation =
        new InterpolationTestAutomation(shooter, hooder, conveyance, shooterConveyance, intake, drivetrain);
    private final BackupShooterAutomation backupShooterAutomation =
        new BackupShooterAutomation(shooter, conveyance, shooterConveyance, intake);

    public RobotContainer() {
        fieldGrid = FieldGridLoader.load("FieldGrid.json");
        registerNamedCommands();
        autoChooser = AutoBuilder.buildAutoChooser();
        SmartDashboard.putData("Auto Mode", autoChooser);
        configureBindings();
    }

    private void registerNamedCommands() {
        NamedCommands.registerCommand("Collect", new IntakeAutomation(intake, intakeRoller));
        NamedCommands.registerCommand(
            "Shoot",
            new ParallelCommandGroup(
                new ShooterAutomation(
                    shooter,
                    hooder,
                    conveyance,
                    shooterConveyance,
                    intake,
                    drivetrain,
                    AlignToPoseSub),
                new AlignToHubCMD(drivetrain, AlignToPoseSub)));
        NamedCommands.registerCommand("Eject", outakeBalls);
    }

    private void configureBindings() {
        configsDriver();
        configuOperator();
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

        // SysId disabled for competition safety
        // driver.backButton().and(driver.yButton()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward));
        // driver.backButton().and(driver.xButton()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse));
        // driver.startButton().and(driver.yButton()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward));
        // driver.startButton(                                              ).and(driver.xButton()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse));

        driver.leftBumperButton().onTrue(drivetrain.runOnce(drivetrain::seedFieldCentric));
        drivetrain.registerTelemetry(logger::telemeterize);

        driver.rightTriggerButton().or(operator.R2()).whileTrue(alignToHub);
    }

    private void configuOperator() {
        operator.L2().whileTrue(intakeAutomation);
        operator.L1().whileTrue(outakeAutomation);

        operator.R2().whileTrue(shooterAutomation);
        operator.triangle().whileTrue(backupShooterAutomation);

        operator.square().onFalse(closeIntake);
        operator.circle().onTrue(openIntake);
        operator.cross().whileTrue(ballsToThroat);
        // operator.R1().whileTrue(interpolationTestAutomation);

        

    }

    private void configOperatorTests() {

        operator.povUp().whileTrue(openIntake);
        operator.povDown().whileTrue(closeIntake);

        operator.square().whileTrue(intakeBalls);
        operator.circle().whileTrue(outakeBalls);

        operator.triangle().whileTrue(ballsToThroat);
        operator.cross().whileTrue(ballsToIntake);

        operator.povRight().whileTrue(hoodTest);
        operator.povLeft().whileTrue(shooterTest);


        operator.L2().whileTrue(intakeAutomation);
        operator.L1().whileTrue(outakeAutomation);
        operator.R2().whileTrue(shooterAutomation);
        operator.R1().whileTrue(interpolationTestAutomation);
    }

    public Command getAutonomousCommand() {
        return autoChooser.getSelected();
    }
}