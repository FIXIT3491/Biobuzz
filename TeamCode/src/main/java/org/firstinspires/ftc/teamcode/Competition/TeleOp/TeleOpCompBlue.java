package org.firstinspires.ftc.teamcode.Competition.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Competition.Commands.Drive.BasicMecanumDrive;

@TeleOp(name = "TeleOp Blue", group = "Blue")
public class TeleOpCompBlue extends OpMode {
    DcMotorEx flywheel;
    DcMotor intake;
    Servo transfer;
    Servo angle;

    boolean prevDpadUp = false;
    boolean prevDpadDown = false;
    boolean prevX = false;
    boolean prevRB = false;
    boolean prevLB = false;
    boolean prevB = false;

    double position = 0.37;

    double targetRPM = 3100;

    static final double TICKS_PER_REV = 28.0;

    static final double GEAR_RATIO = 1.0;
    boolean flywheelRunning = false;

    private BasicMecanumDrive drive;

    double x = 0;
    double y = 0;
    double rx= 0;

    @Override
    public void init() {
        drive = new BasicMecanumDrive(hardwareMap);

        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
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
        if (gamepad1.b) {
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

        //intake
        if (gamepad1.right_trigger > 0.1) {
            intake.setPower(1);
        } else if (gamepad1.left_trigger > 0.1) {
            intake.setPower(-1);
        } else {
            intake.setPower(0);
        }

        // Shooter control
        if (gamepad2.right_trigger > 0.1) {
            flywheelRunning = true;
        } else {
            flywheelRunning = false;
        }

        if (flywheelRunning) {
            flywheel.setVelocity(rpmToTicksPerSecond(targetRPM));
        } else {
            flywheel.setVelocity(rpmToTicksPerSecond(1000));
        }

        // angle
        if (gamepad2.dpad_up && !prevDpadUp) {
            position += 0.01;
        }

        if (gamepad2.dpad_down && !prevDpadDown) {
            position -= 0.01;
        }

        if (gamepad2.x && !prevX) {
            position = 0.35;
        }

        prevDpadUp = gamepad2.dpad_up;
        prevDpadDown = gamepad2.dpad_down;
        prevX = gamepad2.x;

        position = Math.max(0.2, Math.min(0.7, position));

        angle.setPosition(position);

        telemetry.addData("Actuator Position:", position);
        telemetry.addData("Shooter Target RPM:", targetRPM);
        telemetry.addData(
                "Shooter Actual RPM:",
                (flywheel.getVelocity() * 60.0) / (TICKS_PER_REV * GEAR_RATIO)
        );
    }

    private double rpmToTicksPerSecond(double rpm) {
        return (rpm * TICKS_PER_REV * GEAR_RATIO) / 60.0;
    }

    private double ticksPerSecondToRPM(double ticksPerSecond) {
        return (ticksPerSecond * 60.0) / (TICKS_PER_REV * GEAR_RATIO);
    }

}
