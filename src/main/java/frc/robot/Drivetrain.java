package frc.robot;

import java.util.function.DoubleSupplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.drive.DifferentialDrive;
import org.wpilib.units.measure.Voltage;
import org.wpilib.xrp.XRPGyro;
import org.wpilib.xrp.XRPMotor;
import org.wpilib.xrp.XRPOnBoardIO;

public class Drivetrain implements Mechanism {
    XRPMotor lMotor;
    XRPMotor rMotor;
    XRPGyro gyro;
    XRPOnBoardIO light;
    DifferentialDrive driveController;

    public Drivetrain() {
        lMotor = new XRPMotor(0);
        rMotor = new XRPMotor(1);
        rMotor.setInverted(true); // move to configs later
        gyro = new XRPGyro();
        light = new XRPOnBoardIO();
        driveController = new DifferentialDrive(lMotor, rMotor);
    }
    
    public Command driveCommand(DoubleSupplier xVelocity, DoubleSupplier zRotation) {
        return this.runRepeatedly(() -> {
            // System.out.println("I am running!");
            driveController.arcadeDrive(xVelocity.getAsDouble(), zRotation.getAsDouble());
        }).named("Drive Command");
    }
}
