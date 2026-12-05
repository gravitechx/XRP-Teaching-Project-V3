package frc.robot.mechanisms;

import org.wpilib.telemetry.Telemetry;

public class Drivetrain {
    int leftMotorID = 0;
    int rightMotorID = 1;

    public Drivetrain(){
        
        Telemetry.log("created Drivetrain", false);
    }
}
