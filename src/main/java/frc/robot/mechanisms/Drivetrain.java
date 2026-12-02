package frc.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.xrp.XRPMotor;

public class Drivetrain implements Mechanism{
    public XRPMotor leftMotor = new XRPMotor(0);
    public XRPMotor rightMotor = new XRPMotor(1);
    public Drivetrain(){
        Telemetry.log("created drivetrain", true);
        leftMotor.setInverted(true);
    }   
    public Command motorCmd(double meters){
        return this.run((coroutine)->{
            //rightMotor.setVoltage(voltage);
            rightMotor.setVoltage(-6);
            leftMotor.setVoltage(-6);
            double seconds = meters/0.25;
            for (int i = 0; i<(seconds*50); i++){
                coroutine.yield();
            }
            rightMotor.setVoltage(0);
            leftMotor.setVoltage(0);
        }).named("move right");
    }
}
