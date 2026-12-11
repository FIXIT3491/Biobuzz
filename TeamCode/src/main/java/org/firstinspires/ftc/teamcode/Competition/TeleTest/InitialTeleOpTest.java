package org.firstinspires.ftc.teamcode.Competition.TeleTest;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Competition.Commands.Drive.BasicMecanumDrive;

@TeleOp(name = "TeleOp Test", group = "Test")
public class InitialTeleOpTest extends OpMode {
    DcMotorEx flywheel;
    DcMotor intake;
    Servo transfer;
    Servo angle;

    boolean prevDpadLeft = false;
    boolean prevDpadRight = false;
    boolean prevRB = false;
    boolean prevLB = false;
    boolean prevB = false;

    double position = 0.2;
    double targetVelocity;
    boolean flywheelRunning = false;

    private BasicMecanumDrive drive;

    double x = 0;
    double y = 0;
    double rx= 0;

    @Override
    public void init() {

        drive = new BasicMecanumDrive(hardwareMap);

        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        targetVelocity = 1000.0 * flywheel.getMotorType().getTicksPerRev() / 60.0;
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(Servo.class, "transfer");
        transfer.setPosition(0.26);

        angle = hardwareMap.get(Servo.class, "angle");
        angle.setPosition(position);
        flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    @Override
    public void loop() {
        double currentVelocity = flywheel.getVelocity();

        if (gamepad1.back) {drive.resetHeading();}
        if (gamepad1.right_bumper) {
            y = -(gamepad1.left_stick_y / 2);
            x = gamepad1.left_stick_x / 2;
            rx = gamepad1.right_stick_x / 3;
        } else {
            y = -gamepad1.left_stick_y;
            x = gamepad1.left_stick_x;
            rx = gamepad1.right_stick_x;
        }

        drive.drive(y, x, rx);

        if(gamepad1.left_bumper) {
            transfer.setPosition(0.13);
        }
        else {
            transfer.setPosition(0.26);
        }
        if (gamepad1.right_trigger > 0.1) {
            intake.setPower(1);
        } else if (gamepad1.left_trigger > 0.1) {
            intake.setPower(-1);
        } else {
            intake.setPower(0);
        }

        if (gamepad1.a) {
            flywheelRunning = true;
        } else if (gamepad1.b) {
            flywheelRunning = false;
        }
        if(flywheelRunning){
            flywheel.setVelocity(targetVelocity);
        }
        else flywheel.setVelocity(0);

        if (gamepad1.dpad_left && !prevDpadLeft) {
            position += 0.05;
        }
        prevDpadLeft = gamepad1.dpad_left;

        //
        if (gamepad1.dpad_right && !prevDpadRight) {
            position -= 0.05;
        }
        prevDpadRight = gamepad1.dpad_right;

        // increase RPM by 500
        if (gamepad1.dpad_up && !prevRB) {
            targetVelocity += 50;
        }
        prevRB = gamepad1.dpad_up;

        // Decrease RPM by 500
        if (gamepad1.dpad_down && !prevLB) {
            targetVelocity -= 50;;
        }
        prevLB = gamepad1.dpad_down;

        position = Math.max(0.2, Math.min(0.7, position));

        // Toggle flywheel angle
        if (gamepad1.x) {
            angle.setPosition(position);
        }

        telemetry.addData("Actuator Position:", position);
        telemetry.addData("Flywheel Ticks/s:", currentVelocity);
        telemetry.addData("Flywheel target:", targetVelocity);
    }

}
