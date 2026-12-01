package frc.lib.util;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class AdaptiveDriverController {
    public static final int XBOX_PORT = 0;
    public static final int PLAYSTATION_PORT = 3;

    private final CommandXboxController xbox = new CommandXboxController(XBOX_PORT);
    private final CommandPS5Controller ps5 = new CommandPS5Controller(PLAYSTATION_PORT);

    public boolean isXboxController() {
        return DriverStation.isJoystickConnected(XBOX_PORT);
    }

    public boolean isPLayStationController() {
        return DriverStation.isJoystickConnected(PLAYSTATION_PORT);
    }


    public double getLeftYDriver() {
        if(isPLayStationController()) {
            return ps5.getLeftY();
        }
        return isXboxController() ? xbox.getLeftY() : 0.0;
    }

    public double getLeftXDriver() {
        if(isPLayStationController()) {
            return ps5.getLeftX();
        }
        return isXboxController() ? xbox.getLeftX() : 0.0;
    }

    public double getRightXYDriver() {
        if(isPLayStationController()) {
            return ps5.getRightX();
        }
        return isXboxController() ? xbox.getRightX() : 0.0;
    }


    
    public Trigger aButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.cross().getAsBoolean() : xbox.a().getAsBoolean()
        );
    }
    
    public Trigger bButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.circle().getAsBoolean() : xbox.b().getAsBoolean()
        );
    }

   public Trigger backButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.create().getAsBoolean() : xbox.back().getAsBoolean()
        );
    }
   
   public Trigger startButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.options().getAsBoolean() : xbox.start().getAsBoolean()
        );
    }
   
   public Trigger xButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.square().getAsBoolean() : xbox.x().getAsBoolean()
        );
    }
   
   public Trigger yButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.triangle().getAsBoolean() : xbox.y().getAsBoolean()
        );
    }
   
    public Trigger leftBumperButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.L1().getAsBoolean() : xbox.leftBumper().getAsBoolean()
        );
    }
   
    public Trigger rightTriggerButton() {
        return new Trigger(() ->
            isPLayStationController() ? ps5.R2().getAsBoolean() : xbox.rightTrigger(0.2).getAsBoolean()
        );
    }
}
