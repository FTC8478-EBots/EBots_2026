package org.firstinspires.ftc.teamcode.paths;
import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;



import static com.pedropathing.api.Paths.*;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

    public class NewAuton{

        private final PoseFactory poseFactory = PoseFactory.degrees();
        public final Pose start4 = poseFactory.of(183.9812, 37.1452, 90);
        //public final Pose start4 = poseFactory.of(83.9812, 133.1452, 90);
        private final Pose point1 = poseFactory.of(183.9812, 40.1452, 270);
        //private final Pose point1 = poseFactory.of(84.2035, 118.0412, 270);
        private final Pose point2 = poseFactory.of(129.1814, 118.1443, -179.8794);
        private final Pose point3 = poseFactory.of(129.1593, 133.9661, 90.0797);
        private final Pose point4 = poseFactory.of(127.3214, 47.6679, 91.143);
        private final Pose point5 = poseFactory.of(126.4432, 91.6822, 0);

        public Path path1() {
            return Paths.line(start4, point1).tangent();
        }

        public Path path2() {
            return Paths.line(point1, point2).reverseTangent();
        }

        public Path path3() {
            return Paths.line(point2, point3).tangent();
        }

        public Path path4() {
            return Paths.curve(point3, point5, point4).reverseTangent();
        }

         }

