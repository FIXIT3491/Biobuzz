package org.firstinspires.ftc.teamcode.Competition.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Competition.Commands.Drive.BasicMecanumDrive;
import org.firstinspires.ftc.teamcode.Competition.Commands.Launcher.Launcher;

@Autonomous(name = "Front Blue Auto", group = "Blue")
public class FrontBlueAuto extends LinearOpMode {

    private BasicMecanumDrive drive;
    private Launcher launch;
    Servo transfer;
    Servo angle;

    @Override
    public void runOpMode() throws InterruptedException {

        drive = new BasicMecanumDrive(hardwareMap);
        launch = new Launcher(hardwareMap);
        angle = hardwareMap.get(Servo.class, "angle");
        angle.setPosition(0.7);
        drive.brake();

        waitForStart();

        sleep(15000);
        drive.drive(-0.2, 0,0);
        sleep(900);
        drive.drive(0,0,0);
        launch.shoot();
        sleep(1000);
        drive.drive(-0.1,-0.7,0);
        sleep(1250);
    }
}
