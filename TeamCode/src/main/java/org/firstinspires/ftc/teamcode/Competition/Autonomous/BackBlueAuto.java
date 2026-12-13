package org.firstinspires.ftc.teamcode.Competition.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Competition.Commands.Drive.BasicMecanumDrive;
import org.firstinspires.ftc.teamcode.Competition.Commands.Launcher.Launcher;

@Autonomous(name = "Back Blue Auto", group = "Blue")
public class BackBlueAuto extends LinearOpMode {

    private BasicMecanumDrive drive;
    private Launcher launch;
    Servo transfer;
    Servo angle;

    @Override
    public void runOpMode() throws InterruptedException {

        drive = new BasicMecanumDrive(hardwareMap);
        launch = new Launcher(hardwareMap);
        angle = hardwareMap.get(Servo.class, "angle");
        drive.brake();

        waitForStart();

        angle.setPosition(0.7);
        drive.drive(-0.2, 0,0);
        sleep(950);
        drive.drive(0,0,0);
        launch.shoot();
        sleep(1000);
        drive.drive(-0.1,0.7,0);
        sleep(1050);
        drive.drive(-0.6,0.11,0);
        sleep(1750);
        drive.drive(0,0,0);
    }
}
