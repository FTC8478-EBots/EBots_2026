package org.firstinspires.ftc.teamcode.paths;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class HiveDownAdditionDN {

    private final PoseFactory poseFactory = PoseFactory.degrees();
   // public final Pose start1 = poseFactory.of(130, 10, -90);
    //private final Pose point1 = poseFactory.of(116, 59, -90);
    //private final Pose point2 = poseFactory.of(117, 10, -180);
    public final Pose start1 = poseFactory.of(10, 130, -90);
    private final Pose point1 = poseFactory.of(59, 116, -90);
    private final Pose point2 = poseFactory.of(10, 117, -180);
    private final Pose point3 = poseFactory.of(25.26, 99.925, -99);

    public Path path_1() {return line(start1, point1).linear(start1,point1);
    }
    /*public Shooter.shoot( {
follow(follower, shootPreloads);
}*/


    public Path path_2() {
        return line(point1, point2).tangent();
    }

    public Path path_3() {
        return line(point2, point3).tangent();
    }
}
//I Luka and I bum bum