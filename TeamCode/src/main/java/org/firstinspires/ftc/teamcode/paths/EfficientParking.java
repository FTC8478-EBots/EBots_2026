package org.firstinspires.ftc.teamcode.paths;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class EfficientParking {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose start3 = poseFactory.of(0.6675, 105.9952, 90);
    private final Pose point13InchAuton = poseFactory.of(4.1594, 106.2228, 90);


    public Path path13InchAuton() {
        return Paths.line(start3, point13InchAuton).tangent();
    }
}

