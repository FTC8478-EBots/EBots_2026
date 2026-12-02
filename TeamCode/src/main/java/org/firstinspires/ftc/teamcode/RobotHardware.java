package org.firstinspires.ftc.teamcode;


import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.robot.Robot;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.FlowerServo;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Launch;
import org.firstinspires.ftc.teamcode.subsystems.LaunchLight;
import org.firstinspires.ftc.teamcode.subsystems.LiftServo;
import com.qualcomm.hardware.limelightvision.Limelight3A;


public class RobotHardware {
    public Limelight3A limelight;
    private RobotHardware() {
    }
    public void storeHeading(Pose p ) {
        pose = p;
    }

    public Pose getHeading(){
        Pose pose2;
        pose2 = pose;
        pose = null;
        return pose2;
    }

    public static RobotHardware getRobot() {
        if (robotHardware == null) {
            robotHardware = new RobotHardware();
        }
        return robotHardware;
    }
public int autonDelay = 12000;
    private static RobotHardware robotHardware;
    public Launch launch;
    public LaunchLight launchLight;
    //public LiftServo liftServo;
    public FlowerServo flowerServo;
    public Intake intake;
    public ElapsedTime motorTimer;
    public ElapsedTime intakeTimer;
    public Pose pose;

    public void init(HardwareMap hardwareMap, Gamepad gamepad1, Gamepad gamepad2, Telemetry telemetry) {
        launch = new Launch(hardwareMap, gamepad2, telemetry);
        intake = new Intake(hardwareMap, gamepad2, telemetry);
        launchLight = new LaunchLight(hardwareMap, telemetry, "launchLight");
       // liftServo = new LiftServo(hardwareMap, telemetry, "liftServo");
        flowerServo = new FlowerServo(hardwareMap, telemetry, "flowerServo");
        motorTimer = new ElapsedTime();
        intakeTimer = new ElapsedTime();
    }
    //public ElapsedTime stateTimer = new ElapsedTime();
}