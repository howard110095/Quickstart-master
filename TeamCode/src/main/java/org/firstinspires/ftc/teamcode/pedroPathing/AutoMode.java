package org.firstinspires.ftc.teamcode.pedroPathing;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.geometry.Pose;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Configurable
@Autonomous(name = "AutoMode", group = "Examples")
public class AutoMode extends RobotBase {
    private Timer pathTimer, actionTimer, opmodeTimer;
    double place, deltaX, deltaY;
    private int pathState;
    private final Pose startPose = new Pose(0, 0, Math.toRadians(90));
    private final Pose Pose1 = new Pose(0, 20, Math.toRadians(90));
    private final Pose Pose2 = new Pose(0, 20, Math.toRadians(0));

    private Path park;
    private PathChain path1, path2, tracking;

    public void buildPaths() {
        path1 = follower.pathBuilder()
                .addPath(new BezierLine(startPose, Pose1))
                .setLinearHeadingInterpolation(startPose.getHeading(), Pose1.getHeading())
                .build();

        path2 = follower.pathBuilder()
                .addPath(new BezierLine(Pose1, Pose2))
                .setLinearHeadingInterpolation(Pose1.getHeading(), Pose2.getHeading())
                .build();

//        park = new Path(new BezierCurve(scorePose, parkControlPose, parkPose));
//        park.setLinearHeadingInterpolation(scorePose.getHeading(), parkPose.getHeading());
    }

    public void autonomousPathUpdate() {
//        if (pathState == 0) {
//            follower.followPath(path1, true);
//            setPathState(1);
//        } else if (pathState == 1) {
//            if (!follower.isBusy()) {
//                follower.followPath(path2, true);
//                setPathState(2);
//            }
//        }


//        follower.breakFollowing();
//        follower.setMaxPower(0.85);
//
//        final Pose target = new Pose(17.750, 125.500, Math.toRadians(-45));
//        final Path tracking;
//
//        tracking = follower.pathBuilder()
//                .addPath(new BezierLine(follower.getPose(), target))
//                .setLinearHeadingInterpolation(follower.getPose().getHeading(), target.getHeading())
//                .build();
//
//        follower.followPath(tracking, true);
    }

    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.resetTimer();
    }

    /**
     * This is the main loop of the OpMode, it will run repeatedly after clicking "Play".
     **/
    @Override
    public void robotLoop() {
        // These loop the movements of the robot
        follower.update();
        autonomousPathUpdate();
        //limelight
        LLResult llResult = limelight3A.getLatestResult();
        if (llResult != null) {
            telemetry.addData("Current Pipeline", llResult.getPipelineIndex());
            if (llResult.isValid()) {
                if (pathTimer.getElapsedTimeSeconds() > 0.2) {
                    telemetry.addData("Tx", llResult.getTx());
                    telemetry.addData("Ty", llResult.getTy());
                    telemetry.addData("Ta", llResult.getTa());
                    deltaY = (167.3 / Math.pow(llResult.getTa(), 0.5)) - 21;
                    deltaX = llResult.getTx() * deltaY / 34;
                    deltaY -= 25;
                    Pose PoseTarget = new Pose(follower.getPose().getX() + deltaX, follower.getPose().getY() + deltaY, Math.toRadians(90));
                    tracking = follower.pathBuilder()
                            .addPath(new BezierLine(follower.getPose(), PoseTarget))
                            .setLinearHeadingInterpolation(follower.getPose().getHeading(), PoseTarget.getHeading())
                            .build();
                    follower.followPath(tracking, true);

                    telemetry.addData("deltaX", deltaX);
                    telemetry.addData("deltaY", deltaY);
                    pathTimer.resetTimer();
                } else telemetry.addData("time", "running");

            } else {
                follower.breakFollowing();
                telemetry.addData("Yes", "No");

            }

        } else telemetry.addData("No", "No");


        //DC Motor to position

        // Feedback to Driver Hub
        telemetry.addData("path state", pathState);
        telemetry.addData("x", follower.getPose().getX());
        telemetry.addData("y", follower.getPose().getY());
        telemetry.addData("heading", follower.getPose().getHeading());
        telemetry.update();
    }

    /**
     * This method is called once at the init of the OpMode.
     **/
    @Override
    public void robotInit() {
        pathTimer = new Timer();
        opmodeTimer = new Timer();
        opmodeTimer.resetTimer();
        follower.setStartingPose(startPose);
        //telemetry.setMsTransmissionInterval(11);
        limelight3A.pipelineSwitch(2);
        buildPaths();
    }

    /**
     * This method is called continuously after Init while waiting for "play".
     **/
    @Override
    public void robotInitLoop() {
    }

    /**
     * This method is called once at the start of the OpMode.
     * It runs all the setup actions, including building paths and starting the path system
     **/
    @Override
    public void robotStart() {
        limelight3A.start();
        opmodeTimer.resetTimer();
        setPathState(0);
    }

    @Override
    public void robotStop() {
    }
}

