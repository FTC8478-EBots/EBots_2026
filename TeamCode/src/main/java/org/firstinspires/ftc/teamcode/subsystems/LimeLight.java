package org.firstinspires.ftc.teamcode.subsystems;


import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class LimeLight {
    public Telemetry telemetry;
    public Limelight3A limelight3A;
    final double TARGET_TY = -5.0;
    private int[] RedLeft = new int[]{30, 31, 32, 33};
    private int[] RedRight = new int[]{34, 35, 36, 37};
    private int[] BlueLeft = new int[]{38, 39, 40, 41};
    private int[] BlueRight = new int[]{42, 43, 44, 45};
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

public void updateTelemetry(){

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
 public double getDistance() {
    double distance = 1.0;

    LLResult result = limelight3A.getLatestResult();
    if (result != null && result.isValid()) {
        for (LLResultTypes.FiducialResult tag : result.getFiducialResults())
        {if(tag.getFiducialId() ==30)
        distance= tag.getTargetArea();}

        return distance;
     } else{
         return 1.00;}
 }
 public double getRotation () {
     double rotation = 0.0;
     LLResult result = limelight3A.getLatestResult();
     if (result != null && result.isValid()) {
        final double kP_TURN = 0.25;
        final double kP_DRIVE = 0.04;
        for (LLResultTypes.FiducialResult tag : result.getFiducialResults())
        {if(tag.getFiducialId() ==30)
            rotation = result.getTx();
        }
        /*double ty = result.getTy();
        double turn = tx * kP_TURN;
        double drive = (TARGET_TY - ty) * kP_DRIVE;
        turn = Range.clip(turn,-0.5, 0.5);
        drive = Range.clip(drive, -0.5,0.5);
        frontLeft.setPower(drive + turn);
        backLeft.setPower(drive + turn);
        frontRight.setPower(drive - turn);
        backRight.setPower(drive - turn);*/
        return rotation;
     } else{
         return rotation;}
     }
 }

