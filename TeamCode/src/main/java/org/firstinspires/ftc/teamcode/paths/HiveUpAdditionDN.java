package org.firstinspires.ftc.teamcode.paths;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class HiveUpAdditionDN {




        private final PoseFactory poseFactory = PoseFactory.degrees();

        public final Pose start = poseFactory.of(58.8928, 8.1567, -90);
        private final Pose point1 = poseFactory.of(58.8327, 30.6065, -90.1534);
        private final Pose point2 = poseFactory.of(15, 30, -0.6983);
        private final Pose point3 = poseFactory.of(9.18, 8.7,  97.2179); //double check this negative. 8.1003, 13.4663, 99.1861
        private final Pose point4 = poseFactory.of(15, 93, 33.7894);
        private final Pose ControlPoint1 = poseFactory.of(52.8877, 63.776, 0);

        public Path path_1() {
            return Paths.line(start, point1).tangent();
        }

        public Path path_2() {
            return Paths.line(point1, point2).reverseTangent();
        }

        public Path path_3() {
            return Paths.line(point2, point3).tangent();
        }

        public Path path_4() {
            return Paths.curve(point3, ControlPoint1, point4).reverseTangent();
        }
    }







