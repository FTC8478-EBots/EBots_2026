package org.firstinspires.ftc.teamcode.subsystems;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import org.firstinspires.ftc.robotcore.external.Telemetry;

public class FlowerServo {
    private double upposition = 0.75;
    private double downposition = 1;
    Servo lift;
    Telemetry telemetry;


    public FlowerServo(HardwareMap hardwareMap, Telemetry telemetry, String flowerServo) {
        lift = hardwareMap.get(Servo.class, flowerServo);
        this.telemetry = telemetry;
        lift.setPosition(upposition);
        waitMs(500);
        lift.setPosition(downposition);
    }

    public Command flowerup() {
        // Define commands
       /* Command autoLaunch = Command.build();
        autoLaunch.setExecute(() -> launchMotor.setVelocity(LAUNCH_VELOCITY))
                .setDone(() -> launchMotor.getVelocity() > 1200)
                .setEnd(endCondition -> launchServo.setPosition(0.5)); */
        return sequential(
              /*  instant (() ->launchMotor.setVelocity(LAUNCH_VELOCITY)),
                waitUntil(() ->isFast()),
                waitMs(500),
                instant(() ->robot.intake.enable()),*/

                instant(() -> lift.setPosition(upposition))
        );
    }
        public Command flowerdown(){
            // Define commands
       /* Command autoLaunch = Command.build();
        autoLaunch.setExecute(() -> launchMotor.setVelocity(LAUNCH_VELOCITY))
                .setDone(() -> launchMotor.getVelocity() > 1200)
                .setEnd(endCondition -> launchServo.setPosition(0.5)); */
            return sequential(
              /*  instant (() ->launchMotor.setVelocity(LAUNCH_VELOCITY)),
                waitUntil(() ->isFast()),
                waitMs(500),
                instant(() ->robot.intake.enable()),*/

                    instant (() ->lift.setPosition(downposition))
            );
                //wait until Velocity = LAUNCH_VELOCITY
                //double currentVelocity = launchMotor.getVelocity();
                //    waitUntil(currentVelocity>LAUNCH_VELOCITY),
                //waitMs(5000),
                //instant(() ->  flowerServo.setPosition(downposition)),
               // instant(() ->robot.intake.disable()),

              //  instant(() -> launchMotor.setVelocity(0)));
//https://pedropathing.com/docs/ivy/creating-opmodes

    }
}