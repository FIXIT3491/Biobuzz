
package org.firstinspires.ftc.teamcode.Competition.Commands.Launcher;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Launcher {

    private DcMotorEx flywheel;
    private DcMotor intake;
    private Servo transfer;

    private static final double TICKS_PER_REV = 28.0;
    private static final double TARGET_RPM = 3100;

    public Launcher(HardwareMap hardwareMap) {

        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(Servo.class, "transfer");

        transfer.setPosition(0.26);

        flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }

    public void shoot() {

        // Wind up flywheel
        flywheel.setVelocity((TARGET_RPM * TICKS_PER_REV) / 60.0);

        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        // Open transfer and run intake
        transfer.setPosition(0.13);
        intake.setPower(-0.8);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Stop feeding
        intake.setPower(0);
        transfer.setPosition(0.26);
    }
}
