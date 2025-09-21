package org.firstinspires.ftc.teamcode.holonomic;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

class Config {
    private Config() {}
    // Motors are arranged like graph quadrants (front right is 1, front left is 2, etc.)
    static final String[] MOTOR_NAMES = {"frontRightDrive", "frontLeftDrive", "backLeftDrive", "backRightDrive"};
    static final int[] REVERSED_MOTORS = {0, 3};
    static final int MOTOR_RPM = 312; // Drive motor RPM
    static final float MOTOR_TPR = 537.7f; // Ticks per rotation of drive motors
    static final PIDFCoefficients DRIVE_PIDF = new PIDFCoefficients(5, 0, 0, 10); // Go nuts
    static final boolean USE_FIELD_CENTRIC = true; // Sigma mode
    static final RevHubOrientationOnRobot HUB_ORIENTATION = new RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.UP,
            RevHubOrientationOnRobot.UsbFacingDirection.RIGHT
    ); // Tip: look at the robot
    static final float DRIVE_SPEED = 1;
}
