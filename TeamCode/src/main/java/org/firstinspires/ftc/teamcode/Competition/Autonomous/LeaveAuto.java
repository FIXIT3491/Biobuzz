package org.firstinspires.ftc.teamcode.Competition.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Competition.Commands.Drive.BasicMecanumDrive;

@Autonomous(name = "Leave Auto", group = "Z")
public class LeaveAuto extends LinearOpMode {

    private BasicMecanumDrive drive;
    Servo transfer;
    Servo angle;


    @Override
    public void runOpMode() throws InterruptedException {

        drive = new BasicMecanumDrive(hardwareMap);
        angle = hardwareMap.get(Servo.class, "angle");
        angle.setPosition(0.2);
        transfer = hardwareMap.get(Servo.class, "transfer");
        transfer.setPosition(0.26);
        drive.brake();

        waitForStart();

        drive.drive(-0.2, 0,0);
        sleep(1200);
    }
}
