package frc.robot.mechanisms;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.xrp.XRPServo;

public class Arm implements Mechanism {
    private XRPServo armMotor = new XRPServo(4);

    public Arm() {
        
    }

    public Command rotateArm(double angle){
        return this.run(coroutine -> {
            armMotor.setAngle(angle);
        }).named("Rotate arm cmd");
    }


}
