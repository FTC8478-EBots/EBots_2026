package org.firstinspires.ftc.teamcode.subsystems;


import androidx.appcompat.widget.VectorEnabledTintResources;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;
import com.sun.tools.javac.util.List;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.RobotHardware;

import java.util.Vector;

public class LimeLight {
    public Telemetry telemetry;
    public Limelight3A limelight3A;
    final double TARGET_TY = -5.0;
    public final double MINIMUM_TARGET_AREA = 0;
    private int[] RedLeft = new int[]{30, 31, 32, 33};
    private int[] RedRight = new int[]{34, 35, 36, 37};
    Vector<Integer> RedTargets = new Vector<Integer>(List.of(30, 31, 32, 33, 34, 35, 36, 37));
    private int[] BlueLeft = new int[]{38, 39, 40, 41};
    private int[] BlueRight = new int[]{42, 43, 44, 45};
    Vector<Integer> BlueTargets = new Vector<Integer>(List.of(38, 39, 40, 41, 42, 43, 44, 45));

    public LimeLight(HardwareMap hardwareMap, Telemetry telemetry, String name) {
        limelight3A = hardwareMap.get(Limelight3A.class, name);
        this.telemetry = telemetry;
    }

    public void start() {
        limelight3A.setPollRateHz(100);
        limelight3A.pipelineSwitch(0);
        limelight3A.start();
    }

    public void stop() {
        limelight3A.stop();
    }

    public void updateTelemetry() {

        LLResult result = limelight3A.getLatestResult();
        if (result != null && result.isValid()) {
            telemetry.addLine("Target: VALID");
            telemetry.addData("tx (deg)", "%.2f", result.getTx());
            telemetry.addData("ty (deg)", "%.2f", result.getTy());
            telemetry.addData("ta (deg)", "%.2f", result.getTa());
            telemetry.addData("Staleness (ms)", result.getStaleness());
        } else if (result == null) {
            telemetry.addLine("Target: NULL (no frames received)");
        } else {
            telemetry.addLine("Target Connected, no target in view");
        }
        telemetry.update();
    }

    private double calculateDistance(Position position) {
        return Math.pow(position.x * position.x + position.y * position.y + position.z * position.z, 0.5);

    }

    public double getDistance() {
        double distance = 0;
        int number_of_targets_found = 0;
        Vector<Integer> Target = RobotHardware.getRobot().redTeam ? RedTargets : BlueTargets;
        LLResult result = limelight3A.getLatestResult();
        if (result != null && result.isValid()) {
            for (LLResultTypes.FiducialResult tag : result.getFiducialResults())
                if (tag.getTargetArea() > MINIMUM_TARGET_AREA && Target.contains(tag.getFiducialId())) {
                    Position position =
                            tag.getRobotPoseTargetSpace().getPosition();
                    distance += calculateDistance(position);
                    number_of_targets_found++;
                }
        }
        if (number_of_targets_found >0)
            return distance/number_of_targets_found;



        return 1.00;

    }

    public double getRotation() {
        double rotation = 0.0;
        int number_of_targets_found = 0;
        Vector<Integer> Target = RobotHardware.getRobot().redTeam ? RedTargets : BlueTargets;
        LLResult result = limelight3A.getLatestResult();
        if (result != null && result.isValid()) {
            final double kP_TURN = 0.25;
            final double kP_DRIVE = 0.04;
            for (LLResultTypes.FiducialResult tag : result.getFiducialResults()) {
                if (tag.getFiducialId() == 30)
                    rotation = result.getTx();
            }
            if (result != null && result.isValid()) {
                for (LLResultTypes.FiducialResult tag : result.getFiducialResults())
                    if (tag.getTargetArea() > MINIMUM_TARGET_AREA && Target.contains(tag.getFiducialId())) {
                        YawPitchRollAngles orientation =
                                tag.getTargetPoseCameraSpace().getOrientation();
                        rotation += orientation.getYaw();
                        number_of_targets_found++;
                        telemetry.addData("Target Found", tag.getFiducialId());
                        telemetry.addData("Target Yaw", orientation.getYaw());
                        telemetry.addData("Target Size", tag.getTargetArea());
                    }
            }
            }
            if (number_of_targets_found >0)
                return rotation/number_of_targets_found;

            return 0;
        }

}
