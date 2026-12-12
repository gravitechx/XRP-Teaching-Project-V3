package frc.robot;

import java.util.function.DoubleSupplier;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.units.measure.Voltage;
import org.wpilib.xrp.XRPGyro;
import org.wpilib.xrp.XRPMotor;
import org.wpilib.xrp.XRPOnBoardIO;

public class Drivetrain implements Mechanism {
    XRPMotor lMotor;
    XRPMotor rMotor;
    XRPGyro gyro;
    XRPOnBoardIO light;

    public Drivetrain() {
        lMotor = new XRPMotor(0);
        rMotor = new XRPMotor(1);
        rMotor.setInverted(true); // move to configs later
        gyro = new XRPGyro();
        light = new XRPOnBoardIO();
    }

    public void driveWithVoltage(double volts) {
        lMotor.setVoltage(volts);
        rMotor.setVoltage(volts);
    }

    public void driveWithThrottle(double throttle) {
        lMotor.setThrottle(throttle);
        rMotor.setThrottle(throttle);
    }

// Degrees -> void
    public void turn(double degrees, double volts) { // gotta figure out how to actually make it turn to that degree amount
        if (rightTurn(degrees)) {
            lMotor.setVoltage(-volts);
            lMotor.setVoltage(volts);
        } else {
            lMotor.setVoltage(volts);
            lMotor.setVoltage(-volts);
        }
        
      
    }

    private Boolean rightTurn(double degrees) { // might want an angle wrapping function for this later
        if (degrees >= 180) { // wpilib CCW rotation is positive
            return true;
        } else {
            return false;
        }
    }

    public Command driveCommand(DoubleSupplier throttle) {
        return this.runRepeatedly(() -> {
            // System.out.println("I am running!");
            driveWithThrottle(throttle.getAsDouble());
        }).named("Drive Command");
    }
}
