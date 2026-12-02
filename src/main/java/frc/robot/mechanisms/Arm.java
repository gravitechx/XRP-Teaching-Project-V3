package frc.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.math.controller.PIDController;
import org.wpilib.xrp.XRPServo;

public class Arm implements Mechanism{
    PIDController pid = new PIDController(0, 0, 0);
    public XRPServo arm = new XRPServo(4);
    public int degrees = 0;
    
    public Arm(){
    }

    public Command moveArm(int degIncrement){
        return this.run((coroutine)->{
            while (true){
                degrees = Math.clamp(degrees, 30, 120);
                degrees += degIncrement;
                arm.setAngle(degrees);
                coroutine.yield();
            }

        } ).named("move arm");
    }
}
