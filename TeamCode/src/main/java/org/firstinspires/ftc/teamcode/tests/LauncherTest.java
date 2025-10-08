package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name="Launcher Test")
public class LauncherTest extends LinearOpMode {
    private final double rpmToTPS = 103.8 / 60.0;
    private int targetRPM = 0;
    private final int MAX_RPM = 1620;
    private final float DRIVE_RATIO = 2.8f;
    private DcMotorEx launchMotor;

    @Override
    public void runOpMode() throws InterruptedException {
        launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
        launchMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        launchMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while(opModeIsActive()) {
            if (gamepad1.dpad_up && targetRPM <= MAX_RPM) {
                targetRPM += 5;
            } else if (gamepad1.dpad_down && targetRPM >= -MAX_RPM) {
                targetRPM -= 5;
            }
            if (gamepad1.a) { targetRPM = 0; }

            launchMotor.setVelocity(targetRPM * rpmToTPS);

            telemetry.addData("Max Speed", (int) (MAX_RPM * DRIVE_RATIO) + "RPM");
            telemetry.addData("Target", (int) (targetRPM * DRIVE_RATIO) + "RPM");
            telemetry.addData("Wheel Speed", (int) (launchMotor.getVelocity() / rpmToTPS) * DRIVE_RATIO);
            telemetry.update();
        }
    }
}
