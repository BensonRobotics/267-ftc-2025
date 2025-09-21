package org.firstinspires.ftc.teamcode.holonomic;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Controller {
    private final DcMotorEx[] driveMotors = new DcMotorEx[4];
    private final String[] motorNames;
    private final int[] reversedMotors;
    private final double motorTPS;
    private final PIDFCoefficients drivePIDF;
    private final float speedLimit;
    private final boolean useIMU;
    private IMU imu;
    IMU.Parameters parameters;

    public Controller() {
        this.motorNames = Config.MOTOR_NAMES;
        this.motorTPS = (Config.MOTOR_RPM / 60.0) * Config.MOTOR_TPR;
        this.drivePIDF = Config.DRIVE_PIDF;
        this.parameters = new IMU.Parameters(Config.HUB_ORIENTATION);
        this.useIMU = Config.USE_FIELD_CENTRIC;
        this.reversedMotors = Config.REVERSED_MOTORS;
        this.speedLimit = Config.DRIVE_SPEED;
    }

    public void initialize(HardwareMap hardwareMap) {
        for (int i = 0; i < driveMotors.length; i++) {
            driveMotors[i] = hardwareMap.get(DcMotorEx.class, motorNames[i]);
            driveMotors[i].setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
            driveMotors[i].setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
            driveMotors[i].setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, drivePIDF);
        }
        for (int motor : reversedMotors) {
            driveMotors[motor].setDirection(DcMotorSimple.Direction.REVERSE);
        }
        imu = hardwareMap.get(IMU.class, "imu");
        imu.initialize(parameters);
    }

    public void driveWithJoystick(double x, double y, double turn) {
        turn *= speedLimit;
        double stickAngle = Math.atan2(x, y);
        double magnitude = Math.hypot(x, y) * speedLimit;

        double heading = -imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
        double driveAngle = stickAngle - (useIMU ? heading : 0);

        double quarterPi = Math.PI * 0.25;
        double fLBRPower = magnitude * Math.sin(driveAngle + quarterPi);
        double fRBLPower = magnitude * -Math.sin(driveAngle - quarterPi);
        double[] drivePowers = {
                fRBLPower - turn,
                fLBRPower + turn,
                fRBLPower + turn,
                fLBRPower - turn
        };

        double max = 0;
        for (double power : drivePowers) {
            double absolute = Math.abs(power);
            max = Math.max(absolute, max);
        }
        double denominator = Math.max(max, 1);
        for (int i = 0; i < drivePowers.length; i++) {
            drivePowers[i] /= denominator;
            driveMotors[i].setVelocity(drivePowers[i] * motorTPS);
        }
    }

    public void resetYaw() { imu.resetYaw(); }
}