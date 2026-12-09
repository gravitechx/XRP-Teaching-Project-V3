package frc.robot.mechanisms;

import org.wpilib.command3.Mechanism;
import org.wpilib.xrp.XRPServo;

public class Arm implements Mechanism{
    XRPServo arm = new XRPServo(4);
    public Arm(){

    }

    public void setPosition(){
        arm.setAngle(120);
    }

    
}
