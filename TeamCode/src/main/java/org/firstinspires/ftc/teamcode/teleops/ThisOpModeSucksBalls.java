package org.firstinspires.ftc.teamcode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.holonomic.Controller;

@TeleOp(name="This TeleOp Sucks Balls")
public class ThisOpModeSucksBalls extends LinearOpMode {
    private final Controller controller = new Controller();

    @Override
    public void runOpMode() {
        controller.initialize(hardwareMap);

        waitForStart();
        while (opModeIsActive()) {
            double x = gamepad1.left_stick_x;
            double y = -gamepad1.left_stick_y;
            double rx = gamepad1.right_stick_x;
            controller.driveWithJoystick(x, y, rx);

            if (gamepad1.start) { controller.resetYaw(); }
        }
    }
}
