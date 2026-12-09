package frc.robot.mechanisms;

import org.wpilib.telemetry.Telemetry;
import org.wpilib.xrp.XRPMotor;

public class Drivetrain {
    int leftMotorID = 0;
    int rightMotorID = 1;
    XRPMotor leftMotor = new XRPMotor(leftMotorID); 
    XRPMotor rightMotor = new XRPMotor(rightMotorID);
    public Drivetrain(){
        
        Telemetry.log("created Drivetrain", false);
    }

    public void driveForward() {
        leftMotor.setVoltage(5);
        rightMotor.setVoltage(5);
    }
}
