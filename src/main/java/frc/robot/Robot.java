// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.command3.button.CommandXboxController;
import org.wpilib.framework.TimedRobot;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.xrp.XRPMotor;

import frc.robot.mechanisms.Arm;
import frc.robot.mechanisms.Drivetrain;

/**
 * The methods in this class are called automatically corresponding to each
 * mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the
 * package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
    /**
     * This function is run when the robot is first started up and should be used
     * for any
     * initialization code.
     */
    Drivetrain driveSubsystem = new Drivetrain();
    Arm arm = new Arm();
    CommandXboxController controller = new CommandXboxController(0);
    public Robot() {
        // Instantiate our RobotContainer. This will perform all our button bindings,
        // and put our
        // autonomous chooser on the dashboard.
        Telemetry.log("Robot mode" , "no mode");
        arm.setPosition();
        configureBindings();
    }

    public void configureBindings() {
        controller.a().onTrue(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("A","is pressed");
                }
            ).named("Button a pressed")
        );
        controller.a().onFalse(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("A", "is not pressed");
                }      
            ).named("Button a released")
        );

        controller.b().onTrue(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("B","is pressed");
                }
            ).named("Button b pressed")
        );
        controller.b().onFalse(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("B", "is not pressed");
                }      
            ).named("Button b released")
        );

        controller.y().onTrue(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("Y","is pressed");
                }
            ).named("Button y pressed")
        );
        controller.y().onFalse(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("Y", "is not pressed");
                }      
            ).named("Button y released")
        );
        controller.x().onTrue(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("X","is pressed");
                }
            ).named("Button x pressed")
        );
        controller.x().onFalse(Command.noRequirements(
                (coroutine) -> {
                    Telemetry.log("X", "is not pressed");
                }      
            ).named("Button x released")
        );
    }




    /**
     * This function is called every 20 ms, no matter the mode. Use this for items
     * like diagnostics
     * that you want ran during disabled, autonomous, teleoperated and test.
     *
     * <p>
     * This runs after the mode specific periodic functions, but before LiveWindow
     * and
     * SmartDashboard integrated updating.
     */
    @Override
    public void robotPeriodic() {
        Scheduler.getDefault().run();
    }

    /** This function is called once each time the robot enters Disabled mode. */
    @Override
    public void disabledInit() {
    Telemetry.log("Robot mode" , "disabled");
    }


    @Override
    public void disabledPeriodic() {
    }

    @Override
    public void autonomousInit() {
        Telemetry.log("Robot mode" , "auto");
        driveSubsystem.driveForward();
    }

    /**P This function is called periodically during autonomous. */
    @Override
    public void autonomousPeriodic() {
    }

    @Override
    public void teleopInit() {
        Telemetry.log("Robot mode" , "teleop");
    }

    /** This function is called periodically during operator control. */
    @Override
    public void teleopPeriodic() {
    }

    @Override
    public void utilityInit() {
        // Cancels all running commands at the start of test mode.
   Telemetry.log("Robot mode" , "utility");
    }

    /** This function is called periodically during test mode. */
    @Override
    public void utilityPeriodic() {
    }
}
