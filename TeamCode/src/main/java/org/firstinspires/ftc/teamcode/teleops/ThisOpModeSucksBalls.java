package org.firstinspires.ftc.teamcode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.holonomic.Controller;

@TeleOp(name="This TeleOp Sucks Balls")
public class ThisOpModeSucksBalls extends LinearOpMode {
    private final Controller controller = new Controller();
    private CRServo intakeServo;

    @Override
    public void runOpMode() {
        controller.initialize(hardwareMap);
        intakeServo = hardwareMap.get(CRServo.class, "intakeServo");

        waitForStart();
        while (opModeIsActive()) {
            double x = gamepad1.left_stick_x;
            double y = -gamepad1.left_stick_y;
            double rx = gamepad1.right_stick_x;
            controller.driveWithJoystick(x, y, rx);

            if (gamepad1.start) { controller.resetYaw(); }

            if (gamepad1.right_bumper) {
                intakeServo.setPower(1);
            } else if (gamepad1.left_bumper) {
                intakeServo.setPower(-1);
            } else {
                intakeServo.setPower(0);
            }
        }
    }
}
