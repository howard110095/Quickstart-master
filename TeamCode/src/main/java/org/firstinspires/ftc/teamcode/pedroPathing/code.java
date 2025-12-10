//package org.firstinspires.ftc.teamcode.pedroPathing;
//
//import com.bylazar.configurables.annotations.Configurable;
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.geometry.BezierCurve;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.paths.Path;
//import com.pedropathing.paths.PathChain;
//import com.pedropathing.util.Timer;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//
//@Configurable
//@Autonomous(name = "aa", group = "Examples")
//public class aa extends bb {
//    private Timer pathTimer, actionTimer, opmodeTimer;
//    private int pathState;
//    private final Pose startPose = new Pose(9, 111, Math.toRadians(270));
//    private final Pose scorePose = new Pose(14.6, 129.4, Math.toRadians(315));
//    private final Pose pickup1Pose = new Pose(34, 118, Math.toRadians(0));
//    private final Pose pickup2Pose = new Pose(34, 128, Math.toRadians(0));
//    private final Pose pickup3Pose = new Pose(38, 126.2, Math.toRadians(45));
//    private final Pose pickup4Control = new Pose(63, 120, Math.toRadians(270));
//    private final Pose pickup4Pose = new Pose(63, 89.5, Math.toRadians(270));
//    private final Pose pickup5Control = new Pose(67, 120, Math.toRadians(270));
//    private final Pose pickup5Pose = new Pose(67, 89.5, Math.toRadians(270));
//    private final Pose parkControlPose = new Pose(63, 127, Math.toRadians(270));
//    private final Pose parkPose = new Pose(63, 90, Math.toRadians(270));
//
//    private Path park;
//    private PathChain grab1, grab2, grab3, grab4, grab5, score1, score2, score3, score4, score5, score6;
//
//    public void buildPaths() {
//        score1 = follower.pathBuilder()
//                .addPath(new BezierLine(startPose, scorePose))
//                .setLinearHeadingInterpolation(startPose.getHeading(), scorePose.getHeading())
//                .build();
//
//        grab1 = follower.pathBuilder()
//                .addPath(new BezierLine(scorePose, pickup1Pose))
//                .setLinearHeadingInterpolation(scorePose.getHeading(), pickup1Pose.getHeading())
//                .build();
//
//        score2 = follower.pathBuilder()
//                .addPath(new BezierLine(pickup1Pose, scorePose))
//                .setLinearHeadingInterpolation(pickup1Pose.getHeading(), scorePose.getHeading())
//                .build();
//
//        grab2 = follower.pathBuilder()
//                .addPath(new BezierLine(scorePose, pickup2Pose))
//                .setLinearHeadingInterpolation(scorePose.getHeading(), pickup2Pose.getHeading())
//                .build();
//
//        score3 = follower.pathBuilder()
//                .addPath(new BezierLine(pickup2Pose, scorePose))
//                .setLinearHeadingInterpolation(pickup2Pose.getHeading(), scorePose.getHeading())
//                .build();
//
//        grab3 = follower.pathBuilder()
//                .addPath(new BezierLine(scorePose, pickup3Pose))
//                .setLinearHeadingInterpolation(scorePose.getHeading(), pickup3Pose.getHeading())
//                .build();
//
//        score4 = follower.pathBuilder()
//                .addPath(new BezierLine(pickup3Pose, scorePose))
//                .setLinearHeadingInterpolation(pickup3Pose.getHeading(), scorePose.getHeading())
//                .build();
//
//        grab4 = follower.pathBuilder()
//                .addPath(new BezierCurve(scorePose, pickup4Control, pickup4Pose))
//                .setLinearHeadingInterpolation(scorePose.getHeading(), pickup4Pose.getHeading())
//                .build();
//
//        score5 = follower.pathBuilder()
//                .addPath(new BezierCurve(pickup4Pose, pickup4Control, scorePose))
//                .setLinearHeadingInterpolation(pickup4Pose.getHeading(), scorePose.getHeading())
//                .build();
//
//        grab5 = follower.pathBuilder()
//                .addPath(new BezierCurve(scorePose, pickup5Control, pickup5Pose))
//                .setLinearHeadingInterpolation(scorePose.getHeading(), pickup4Pose.getHeading())
//                .build();
//
//        score6 = follower.pathBuilder()
//                .addPath(new BezierCurve(pickup5Pose, pickup5Control, scorePose))
//                .setLinearHeadingInterpolation(pickup5Pose.getHeading(), scorePose.getHeading())
//                .build();
//
//        park = new Path(new BezierCurve(scorePose, parkControlPose, parkPose));
//        park.setLinearHeadingInterpolation(scorePose.getHeading(), parkPose.getHeading());
//    }
//
//    /**
//     * This switch is called continuously and runs the pathing, at certain points, it triggers the action state.
//     * Everytime the switch changes case, it will reset the timer. (This is because of the setPathState() method)
//     * The followPath() function sets the follower to run the specific path, but does NOT wait for it to finish before moving on.
//     */
//    public void autonomousPathUpdate() {
//        // 1
//        if (pathState == 0) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//            setPathState(101);
//        } else if (pathState == 101) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.2) setPathState(102);
//        } else if (pathState == 102) {
//            follower.followPath(score1, true);
//            setPathState(103);
//        } else if (pathState == 103) {
//            if (!follower.isBusy()) setPathState(104);
//        } else if (pathState == 104) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.2) setPathState(105);
//        } else if (pathState == 105) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            if (pathTimer.getElapsedTimeSeconds() >= putBucketTime) setPathState(1);
//        }
//
//        // 2
//
//        else if (pathState == 1) {
//            if (!follower.isBusy()) {
//                slideTarget = 35;
//                armTarget = -5;
//                wristCombo(wrist_down, 0);
//                clawCombo(claw_bigger, intake_on);
//                follower.followPath(grab1, true);
//                setPathState(201);
//            }
//        } else if (pathState == 201) {
//            if (!follower.isBusy()) setPathState(202);
//        } else if (pathState == 202) {
//            armTarget = arm_catch;
//            if (pathTimer.getElapsedTimeSeconds() >= 0.3) setPathState(203);
//        } else if (pathState == 203) {
//            clawCombo(claw_Close, intake_on);
//            if (pathTimer.getElapsedTimeSeconds() >= clawCloseTime) setPathState(2);
//        } else if (pathState == 2) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//            clawCombo(claw_Close, intake_off);
//            if (!follower.isBusy()) {
//                follower.followPath(score2, true);
//                setPathState(301);
//            }
//        } else if (pathState == 301) {
//            if (!follower.isBusy()) setPathState(302);
//        } else if (pathState == 302) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.1) setPathState(303);
//        } else if (pathState == 303) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            if (pathTimer.getElapsedTimeSeconds() >= putBucketTime) setPathState(3);
//        }
//
//        // 3
//
//        else if (pathState == 3) {
//            if (!follower.isBusy()) {
//                slideTarget = 35;
//                armTarget = -5;
//                wristCombo(wrist_down, 0);
//                clawCombo(claw_bigger, intake_on);
//                follower.followPath(grab2, true);
//                setPathState(401);
//            }
//        } else if (pathState == 401) {
//            if (!follower.isBusy()) setPathState(402);
//        } else if (pathState == 402) {
//            armTarget = arm_catch;
//            if (pathTimer.getElapsedTimeSeconds() >= 0.3) setPathState(403);
//        } else if (pathState == 403) {
//            clawCombo(claw_Close, intake_on);
//            if (pathTimer.getElapsedTimeSeconds() >= clawCloseTime) setPathState(4);
//        } else if (pathState == 4) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//            clawCombo(claw_Close, intake_off);
//            if (!follower.isBusy()) {
//                follower.followPath(score3, true);
//                setPathState(501);
//            }
//        } else if (pathState == 501) {
//            if (!follower.isBusy()) setPathState(502);
//        } else if (pathState == 502) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.1) setPathState(503);
//        } else if (pathState == 503) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            if (pathTimer.getElapsedTimeSeconds() >= putBucketTime) setPathState(5);
//        }
//
//        // 4
//
//        else if (pathState == 5) {
//            if (!follower.isBusy()) {
//                slideTarget = 35;
//                armTarget = -5;
//                wristCombo(wrist_down, wrist_delta);
//                clawCombo(claw_bigger, intake_on);
//                follower.followPath(grab3, true);
//                setPathState(601);
//            }
//        } else if (pathState == 601) {
//            if (!follower.isBusy()) setPathState(6011);
//        } else if (pathState == 6011) {
//            if (pathTimer.getElapsedTimeSeconds() > 0.1) setPathState(602);
//        } else if (pathState == 602) {
//            armTarget = arm_catch;
//            if (pathTimer.getElapsedTimeSeconds() >= 0.4) setPathState(603);
//        } else if (pathState == 603) {
//            clawCombo(claw_Close, intake_on);
//            if (pathTimer.getElapsedTimeSeconds() >= clawCloseTime) setPathState(6);
//        } else if (pathState == 6) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//            clawCombo(claw_Close, intake_off);
//            if (!follower.isBusy()) {
//                follower.followPath(score4, true);
//                setPathState(701);
//            }
//        } else if (pathState == 701) {
//            if (!follower.isBusy()) setPathState(702);
//        } else if (pathState == 702) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.1) setPathState(703);
//        } else if (pathState == 703) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            if (pathTimer.getElapsedTimeSeconds() >= putBucketTime) setPathState(7);
//        }
//
//        // 5
//
//        else if (pathState == 7) {
//            if (!follower.isBusy()) {
//                slideTarget = 35;
//                armTarget = -10;
//                wristCombo(wrist_ground, 0);
//                clawCombo(claw_Close, intake_off);
//                follower.followPath(grab4, true);
//                setPathState(801);
//            }
//        } else if (pathState == 801) {
//            if (pathTimer.getElapsedTimeSeconds() > 0.3) setPathState(802);
//        } else if (pathState == 802) {
//            wristCombo(wrist_ground, 0);
//            clawCombo(claw_Close, intake_on);
//            setPathState(803);
//        } else if (pathState == 803) {
//            if (!follower.isBusy()) {
//                slideTarget = 65;
//                armTarget = -22;
//                setPathState(804);
//            }
//        } else if (pathState == 804) {
//            if (slidePosNow >= 63) setPathState(805);
//        } else if (pathState == 805) {
//            if (pathTimer.getElapsedTimeSeconds() > 0.4) setPathState(806);
//        } else if (pathState == 806) {
//            slideTarget = smin;
//            if (OutColor == color_detect()) clawCombo(claw_Close, -intake_on);
//            else clawCombo(claw_Close, intake_off);
//            if (pathTimer.getElapsedTimeSeconds() > 0.5) setPathState(8);
//        } else if (pathState == 8) {
//            armTarget = arm_ready;
//            if (!follower.isBusy()) {
//                follower.followPath(score5, true);
//                setPathState(901);
//            }
//        } else if (pathState == 901) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.5) setPathState(902);
//        } else if (pathState == 902) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//            clawCombo(claw_Close, intake_off);
//            setPathState(903);
//        } else if (pathState == 903) {
//            if (!follower.isBusy()) setPathState(904);
//        } else if (pathState == 904) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.1) setPathState(905);
//        } else if (pathState == 905) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            if (pathTimer.getElapsedTimeSeconds() >= putBucketTime) setPathState(9);
//        }
//
//        // 6
//
//        else if (pathState == 9) {
//            if (!follower.isBusy()) {
//                slideTarget = 35;
//                armTarget = -10;
//                wristCombo(wrist_ground, 0);
//                clawCombo(claw_Close, intake_off);
//                follower.followPath(grab5, true);
//                setPathState(1001);
//            }
//        } else if (pathState == 1001) {
//            if (pathTimer.getElapsedTimeSeconds() > 0.3) setPathState(1002);
//        } else if (pathState == 1002) {
//            wristCombo(wrist_ground, 0);
//            clawCombo(claw_Close, intake_on);
//            setPathState(1003);
//        } else if (pathState == 1003) {
//            if (!follower.isBusy()) {
//                slideTarget = 65;
//                armTarget = -22;
//                setPathState(1004);
//            }
//        } else if (pathState == 1004) {
//            if (slidePosNow >= 63) setPathState(1005);
//        } else if (pathState == 1005) {
//            if (pathTimer.getElapsedTimeSeconds() > 0.4) setPathState(1006);
//        } else if (pathState == 1006) {
//            slideTarget = smin;
//            if (OutColor == color_detect()) clawCombo(claw_Close, -intake_on);
//            else clawCombo(claw_Close, intake_off);
//            if (pathTimer.getElapsedTimeSeconds() > 0.5) setPathState(10);
//        } else if (pathState == 10) {
//            armTarget = arm_ready;
//            if (!follower.isBusy()) {
//                follower.followPath(score6, true);
//                setPathState(1101);
//            }
//        } else if (pathState == 1101) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.5) setPathState(1102);
//        } else if (pathState == 1102) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//            clawCombo(claw_Close, intake_off);
//            setPathState(1103);
//        } else if (pathState == 1103) {
//            if (!follower.isBusy()) setPathState(1104);
//        } else if (pathState == 1104) {
//            if (pathTimer.getElapsedTimeSeconds() >= 0.1) setPathState(1105);
//        } else if (pathState == 1105) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            if (pathTimer.getElapsedTimeSeconds() >= putBucketTime) setPathState(11);
//        }
//
//        //park
//
//        else if (pathState == 11) {
//            if (!follower.isBusy()) {
//                slideTarget = smin;
//                wristCombo(wrist_down, 0);
//                clawCombo(claw_Close, intake_off);
//                follower.followPath(park, true);
//                setPathState(12);
//            }
//        } else if (pathState == 12) {
//            if (slidePosNow < 50) {
//                wristCombo(wrist_wall, 0);
//                armTarget = 52;
//                setPathState(-1);
//            }
//        }
//    }
//
//    public void setPathState(int pState) {
//        pathState = pState;
//        pathTimer.resetTimer();
//    }
//
//    /**
//     * This is the main loop of the OpMode, it will run repeatedly after clicking "Play".
//     **/
//    @Override
//    public void robotLoop() {
//        // These loop the movements of the robot
//        follower.update();
//        autonomousPathUpdate();
//
//        //DC Motor to position
//        slideToPosition(slideTarget);
//        armTurn2angle(armTarget);
//
//        // Feedback to Driver Hub
//        telemetry.addData("path state", pathState);
//        telemetry.addData("x", follower.getPose().getX());
//        telemetry.addData("y", follower.getPose().getY());
//        telemetry.addData("heading", follower.getPose().getHeading());
//        telemetry.addData("armTarget", armTarget);
//        telemetry.update();
//    }
//
//    /**
//     * This method is called once at the init of the OpMode.
//     **/
//    @Override
//    public void robotInit() {
//        pathTimer = new Timer();
//        opmodeTimer = new Timer();
//        opmodeTimer.resetTimer();
//        follower.setStartingPose(startPose);
//        buildPaths();
//    }
//
//    /**
//     * This method is called continuously after Init while waiting for "play".
//     **/
//    @Override
//    public void robotInitLoop() {
//        wristCombo(wrist_init, delta_init);
//        clawCombo(claw_Close, intake_off);
//        armTurn2angle(arm_init);
//        slideToPosition(smin);
//        armTarget = arm_init;
//        slideTarget = smin;
//    }
//
//    /**
//     * This method is called once at the start of the OpMode.
//     * It runs all the setup actions, including building paths and starting the path system
//     **/
//    @Override
//    public void robotStart() {
//        opmodeTimer.resetTimer();
//        setPathState(0);
//    }
//
//    @Override
//    public void robotStop() {
//    }
//}
//







//package org.firstinspires.ftc.teamcode.pedroPathing;
//import static com.arcrobotics.ftclib.util.MathUtils.clamp;
//import androidx.core.content.pm.PermissionInfoCompat;
//
//import com.bylazar.configurables.annotations.Configurable;
//import com.arcrobotics.ftclib.controller.PIDController;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.Pose;
//import com.bylazar.telemetry.PanelsTelemetry;
//import com.bylazar.telemetry.TelemetryManager;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.geometry.BezierLine;
//import com.pedropathing.geometry.Pose;
//import com.pedropathing.paths.HeadingInterpolator;
//import com.pedropathing.paths.Path;
//import com.pedropathing.paths.PathChain;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import java.util.function.Supplier;
//
//
//import com.qualcomm.hardware.limelightvision.Limelight3A;
//import com.qualcomm.hardware.lynx.LynxModule;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.hardware.AnalogInput;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.DcMotorEx;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.Gamepad;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.hardware.ServoImplEx;
//import com.qualcomm.robotcore.hardware.ColorSensor;
//import org.firstinspires.ftc.vision.VisionPortal;
//import org.firstinspires.ftc.vision.VisionProcessor;
//import java.util.List;
//
//@Configurable
//@TeleOp
//public abstract class bb extends OpMode {
//    public Follower follower;
//    public static Pose startingPose; //See ExampleAuto to understand how to use this
//    private boolean automatedDrive;
//    private Supplier<PathChain> pathChain;
//    private TelemetryManager telemetryM;
//    private boolean slowMode = false;
//    private double slowModeMultiplier = 0.5;
//
//    //-----------------------------------------
//    public ColorSensor CS;
//    public final Pose startPose = new Pose(0, 0, 0);
//    protected Limelight3A limelight; // Limelight 相機，用於目標追蹤
//    protected DcMotorEx SlideFront, SlideBack, ArmUp, ArmDown; //定義直流馬達
//    protected CRServo Left, Right; // 手腕控制伺服馬達 (左/右)
//    protected Servo Claw, Lwrist, Rwrist; // 爪子控制伺服馬達
//    private PIDController ArmPID = new PIDController(0, 0, 0); // 手臂 PID 控制器
//    private PIDController SlidePID = new PIDController(0, 0, 0); // 升降滑軌 PID 控制器
//
//    //-------------arm--------
//    public static double armTarget = 49; //手臂目標角度
//    public static double armP = 0.04, armI = 0.04, armD = 0.002, armF = 0.04; //手臂 PID 參數  0.04~0.175
//    public static double armPosNow, armOutput; //now degree
//    public static double armUpLimit = 118, armBottomLimit = -47, armPowerMax = 1, armPowerMin = -0.6;
//    public static double armEnc2deg = 751.8 * 4.2 / 360;  //編碼器值換算角度
//    public static double armOffset = -42; // 起始角度   偏移量
//
//    //---------------- slide -------------
//    public static double slideP = 0.4, slideI = 0, slideD = 0.01, slideF = 0; // 吊掛滑軌前饋
//    public static double slideOffset = 0; // 滑軌前饋係數
//    public static double slide_motorEnc = 145.1; // 滑軌馬達編碼器常數
//    public static double slide_Ratio = 1 / 1.5; // 傳動比
//    public static double slide2length = slide_motorEnc * slide_Ratio / 0.8; // 編碼器值轉長度
//    public double slidePower;
//    public static double smax = 84.8, smin = 28; // slide length limit
//    public static double slidePosNow = 0; //slide current CM
//    public double slideTarget = 0; //slide Target CM
//
//    //-----------------position-----------------
//    public static double clawCloseTime = 0.2, putBucketTime = 0.45, claw_bigger = 0.52, claw_Close = 0.63, clawWallClose = 0.68, intake_on = 1, intake_off = 0;
//    public static double wrist_pos = 0, wrist_all_pose = 0.8 /*0.75*/, wrist_delta = 0.06, wrist_position = 0;
//    public static double wrist_init = 0, delta_init = 0.16, wrist_ready = 0.68/*0.64*/, wrist_down = 0.64/*0.6*/, wrist_basket = 0.27/*0.25*/, wrist_wall = 0.33/*0.3*/, wrist_hang = 0.27/*0.23*/, wrist_ground = 0.38/*0.4*/;
//    public static double arm_init = -48, arm_robot = 70, arm_ready = 0, arm_catch = -24, arm_basket = 88, arm_wall = 3, arm_hang = 36;
//    public static double slide_ready = 33, slide_basket = 83.5, slide_wall = 30, slide_hang = 45;
//    public static double slide_robot = 81, slide2floor = 50.5, slide2floor_down = 58, slide3floor = 28;
//    public static double slideBackHang = 32, armBackHang = 117, wristBackHang = 0.44, deltaBackHang = 0.2;
//    public boolean isHangingMode = false; //hang mode
//    //---------teleOp---------------
//    public boolean Button1A = false, Button1B = false, Button1X = false, Button1Y = false;
//    public boolean Button1LB = false, Button1RB = false, Button1DL = false, Button1DR = false;
//    public boolean Button1LSB = false, Button1RSB = false;
//    public int yellow_count = 0, hang_count = 0, hang_robot_count = 0, intakeout_count = 0, NowMode = 1;
//    static public int yellow_step = 5, hang_step = 5;
//
//    // auto floor
//    public boolean downCatch = false, isReset = false;
//    public int OutColor = 1; // 1->red 3->blue
//
//    Gamepad.RumbleEffect effect = new Gamepad.RumbleEffect.Builder()
//            .addStep(1.0, 1.0, 1000) // 右馬達全速震動 1000 毫秒
//            .addStep(0.0, 0.0, 1000) // 暫停 1000 毫秒
//            .build();
//
//    public void init() {
//        //follower
//        follower = Constants.createFollower(hardwareMap);
//        follower.setStartingPose(startingPose == null ? new Pose() : startingPose);
//        follower.update();
//        telemetryM = PanelsTelemetry.INSTANCE.getTelemetry();
//
//        pathChain = () -> follower.pathBuilder() //Lazy Curve Generation
//                .addPath(new Path(new BezierLine(follower::getPose, new Pose(45, 98))))
//                .setHeadingInterpolation(HeadingInterpolator.linearFromPoint(follower::getHeading, Math.toRadians(45), 0.8))
//                .build();
//
//        //motor
//        CS = hardwareMap.get(ColorSensor.class, "cs");
//        SlideFront = hardwareMap.get(DcMotorEx.class, "sf");
//        SlideBack = hardwareMap.get(DcMotorEx.class, "sb");
//        ArmUp = hardwareMap.get(DcMotorEx.class, "au");
//        ArmDown = hardwareMap.get(DcMotorEx.class, "ad");
//        SlideFront.setDirection(DcMotorEx.Direction.FORWARD);
//        SlideBack.setDirection(DcMotorEx.Direction.FORWARD);
//        ArmUp.setDirection(DcMotorEx.Direction.REVERSE);
//        ArmDown.setDirection(DcMotorEx.Direction.FORWARD);
//        Left = hardwareMap.get(CRServo.class, "l");
//        Right = hardwareMap.get(CRServo.class, "r");
//        Claw = hardwareMap.get(Servo.class, "claw");
//        Lwrist = hardwareMap.get(Servo.class, "lw");
//        Rwrist = hardwareMap.get(Servo.class, "rw");
//        Right.setDirection(CRServo.Direction.REVERSE);
//        limelight = hardwareMap.get(Limelight3A.class,"lime");
//
//        robotInit(); // 執行自定義初始化邏輯
//
//        //ENCODER
//        if (!isReset) {
//            SlideBack.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//            ArmUp.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//            isReset = true;
//        }
//
//        //motor mode
//        SlideFront.setPower(0);
//        SlideFront.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        SlideBack.setPower(0);
//        SlideBack.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        ArmUp.setPower(0);
//        ArmUp.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        ArmDown.setPower(0);
//        ArmDown.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//        telemetry.addData("init", "done");
//        telemetry.update();
//    }
//
//    public void init_loop() {
//        // 等待比賽開始
//        robotInitLoop();
//        telemetry.addData("Status", "Waiting for start...");
//        telemetry.update();
//    }
//
//    public void start() {
//        robotStart();
//    }
//
//    public void loop() {
//        robotLoop(); //比賽進行中，自定義執行邏輯
//    }
//
//    public void stop() {
//        robotStop();
//        //limelight.stop(); // 停止 Limelight
//    }
//
//    //
//    protected abstract void robotInit();
//
//    protected abstract void robotInitLoop();
//
//    protected abstract void robotStart();
//
//    protected abstract void robotLoop();
//
//    protected abstract void robotStop();
//
//    // 手臂轉動到指定角度
//    public void armTurn2angle(double target) {
//        armPosNow = ArmUp.getCurrentPosition() / armEnc2deg + armOffset; // 計算當前角度
//        if (slidePosNow >= 50 && target <= 15 && armPosNow > 15) target = armPosNow;
//        target = clamp(target, armBottomLimit, armUpLimit); // 限制目標角度範圍
//        //28 -> 0 ; 80 -> 0.16
//        armF = (slidePosNow - smin) / (smax - smin) * 0.16 + 0;// 計算前饋
//        ArmPID.setPID(armP, armI, armD); // 設置 PID
//        ArmPID.setTolerance(10); // 設置誤差容忍度
//        armOutput = ArmPID.calculate(armPosNow, target) + armF * Math.cos(Math.toRadians(armPosNow))/* */; // 計算輸出
//        armOutput = clamp(armOutput, armPowerMin, armPowerMax); // 限制輸出範圍
//        ArmUp.setPower(armOutput);
//        ArmDown.setPower(armOutput);
//    }
//
//    public void armOn(double target) {
//        armPosNow = ArmUp.getCurrentPosition() / armEnc2deg + armOffset; // 計算當前角度
//        target = clamp(target, armBottomLimit, armUpLimit); // 限制目標角度範圍
//        if (target - armPosNow >= 1) armOutput = 1;
//        else if (Math.abs(target - armPosNow) < 1) armOutput = target - armPosNow;
//        else armOutput = -1;
//        ArmUp.setPower(armOutput);
//        ArmDown.setPower(armOutput);
//    }
//
//    // 滑軌移動到指定位置
//    public void slideToPosition(double slidePos) {
//        slidePosNow = (SlideBack.getCurrentPosition() / slide2length) * 2 + smin + slideOffset; // 計算當前位置
//        slidePos = clamp(slidePos, smin, smax); // 限制目標範圍
//        SlidePID.setPID(slideP, slideI, slideD); // 設置 PID
//        slidePower = SlidePID.calculate(slidePosNow, slidePos) + Math.sin(Math.toRadians(slidePosNow)) * slideF; // 計算輸出
//        SlideFront.setPower(slidePower);
//        SlideBack.setPower(slidePower);
//    }
//
//    public void slideOn(double slidePos) {
//        slidePosNow = (SlideBack.getCurrentPosition() / slide2length) * 2 + smin + slideOffset; // 計算當前位置
//        slidePos = clamp(slidePos, smin, smax); // 限制目標範圍
//        SlidePID.setPID(slideP, slideI, slideD); // 設置 PID
//        if (slidePos - slidePosNow >= 1) slidePower = 1;
//        else if (Math.abs(slidePos - slidePosNow) < 1) slidePower = slidePos - slidePosNow;
//        else slidePower = -1;
//        SlideFront.setPower(slidePower);
//        SlideBack.setPower(slidePower);
//    }
//
//    public void wristCombo(double pose, double delta) {
//        Lwrist.setPosition(wrist_all_pose - pose + delta);
//        Rwrist.setPosition(pose);
//    }
//
//    public void clawCombo(double pose, double power) {
//        Claw.setPosition(pose);
//        Left.setPower(power);
//        Right.setPower(power);
//    }
//
//    public void autoFloor() {
//        //255 -> 355
//        slidePosNow = (SlideBack.getCurrentPosition() / slide2length) * 2 + smin + slideOffset;
//        armTarget = -Math.toDegrees(Math.asin(16 / slidePosNow));
//        wrist_pos = -Math.toDegrees(Math.asin(16 / slidePosNow)) / 250 / 355 * 255;
//        wrist_pos += 0.38;
//        wristCombo(wrist_pos, 0);
//        if (gamepad1.left_bumper) clawCombo(claw_Close, -intake_on);
//        else clawCombo(claw_Close, intake_on);
//    }
//
//    // 計算角度誤差
////    private double calculateAngleError(double target, double current) {
////        double error = target - current;
////        if (error > 180) error -= 360; // 誤差大於 180 時，取反方向
////        if (error < -180) error += 360; // 誤差小於 -180 時，取反方向
////        return error;
////    }
//    // 將 Limelight 輸出轉換為 Pose2d
////    public void convertToPose2d(String telemetryOutput) {
////        limelight.stop();
////        String positionData = telemetryOutput.split("position=\\(")[1].split("\\)")[0];
////        String orientationData = telemetryOutput.split("yaw=")[1].split(",")[0];
////        String[] positionParts = positionData.split(" ");
////        double xMeters = Double.parseDouble(positionParts[0]);
////        double yMeters = Double.parseDouble(positionParts[1]);
////        double yawDegrees = Double.parseDouble(orientationData);
////        x_target = xMeters * 39.3701;
////        y_target = yMeters * 39.3701;
////        heading_target = yawDegrees;
////    }
//
//    public double Rpercent() {
//        return (double) CS.red() / (CS.red() + CS.green() + CS.blue());
//    }
//
//    public double Gpercent() {
//        return (double) CS.green() / (CS.red() + CS.green() + CS.blue());
//    }
//
//    public double Bpercent() {
//        return (double) CS.blue() / (CS.red() + CS.green() + CS.blue());
//    }
//
//    public int color_detect() {
//        if (Rpercent() < 0.45 && Bpercent() < 0.2) return 2; //yellow
//        else if (Rpercent() > 0.35) return 1; //red
//        else if (Bpercent() > 0.42) return 3; //blue
//        else return 0;
//    }
//}




//package org.firstinspires.ftc.teamcode.pedroPathing;
//
//import static com.arcrobotics.ftclib.util.MathUtils.clamp;
//import com.bylazar.configurables.annotations.Configurable;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//@Configurable
//@TeleOp(name = "tt", group = "Linear OpMode")
//public class tt extends bb {
//    public static double for_testing_1 = 0, for_testing_2 = 0, for_testing_3 = 0;   //0.53 0.94
//    public boolean catching = false, laststep = false;
//
//    @Override
//    public void robotInit() {
//        isReset = true;
//    }
//
//    @Override
//    protected void robotInitLoop() {
//        //target
//        wristCombo(wrist_wall, 0);
//        clawCombo(claw_Close, intake_off);
//        armTurn2angle(52);
//        slideToPosition(smin);
//        armTarget = 52;
//        slideTarget = smin;
//    }
//
//    @Override
//    public void robotStart() {
//        follower.startTeleopDrive();
//    }
//
//    @Override
//    public void robotLoop() {
//        //button mode
//        step_logic();
//        yellow_logic();
//        hang_logic();
//        hang_robot_logic();
//        //intakeout_logic();
//
//        if (gamepad1.left_bumper) {
//            Left.setPower(-intake_on);
//            Right.setPower(-intake_on);
//        }
//
//        //renew position
//        if (gamepad2.left_stick_button) armOffset += gamepad2.left_stick_y * 0.3;
////        armPosNow = ArmUp.getCurrentPosition() / armEnc2deg + armOffset; // 計算當前角度
////        armTarget = armPosNow - gamepad2.left_stick_y*0.3;
//        if (gamepad2.right_stick_button) slideOffset += gamepad2.right_stick_y * 0.3;
//        if (gamepad1.right_stick_button) slideTarget = 40;
//
//        //catching wrist turn
//        if (catching && !downCatch) {
//            if (gamepad1.dpad_left && !Button1DL) wrist_position -= wrist_delta;
//            if (gamepad1.dpad_right && !Button1DR) wrist_position += wrist_delta;
//            wrist_position = clamp(wrist_position, -wrist_delta * 2, wrist_delta * 2);
//            wristCombo(wrist_ready, wrist_position);
//            Button1DL = gamepad1.dpad_left;
//            Button1DR = gamepad1.dpad_right;
//        } else if (catching) {
//            if (gamepad1.dpad_up) slideTarget += 0.8;
//            if (gamepad1.dpad_down) slideTarget -= 0.8;
//            slideTarget = clamp(slideTarget, smin, smax);
//            autoFloor();
//        }
//
//        //slide
//        if (gamepad1.dpad_up) slideTarget += 0.8;
//        if (gamepad1.dpad_down) slideTarget -= 0.8;
//        slideTarget = clamp(slideTarget, smin, smax);
//
//        //hang
//        if (!isHangingMode) slideToPosition(slideTarget);
//        else slideOn(slideTarget);
//
//        //arm
//        if (!laststep) armTurn2angle(armTarget);
//        else {
//            armOn(armTarget);
//            if (armPosNow < -27) laststep = false;
//        }
//
//        // 底盤遙控
//        double axial = -gamepad1.left_stick_y;
//        double lateral = -gamepad1.left_stick_x;
//        double yaw = gamepad1.right_stick_x * 0.6 + (gamepad1.right_trigger - gamepad1.left_trigger) * 0.25;
//        follower.setTeleOpDrive(axial, lateral, -yaw, true);
//        follower.update();
//
//        // 顯示數據
////        telemetry.addData("slidePosNow", slidePosNow);
//        telemetry.addData("armPosNow", armPosNow);
////        telemetry.addData("X", follower.getPose().getX());
////        telemetry.addData("Y", follower.getPose().getY());
////        telemetry.addData("Heading", follower.getPose().getHeading());
////        telemetry.addData("armOffset", armOffset);
//        telemetry.update();
//    }
//
//    void step_logic() {
//        // reset
//        if (gamepad1.a && !Button1A) {
//            yellow_count = 1;
//            hang_count = 0;
//            hang_robot_count = 0;
//            wrist_position = 0;
//
//            slideTarget = slide_ready;
//            armTarget = arm_ready;
//            wristCombo(wrist_ready, 0);
//            clawCombo(claw_Close, intake_off);
//            downCatch = false;
//            catching = true;
//        }
//
//        // last step
//        if (gamepad1.x && !Button1X) {
//            if (NowMode == 1) yellow_On(-1);
//            else if (NowMode == 2) hang_robot_On(7, -1);
//            else if (NowMode == 3) hang_On(-1);
//        }
//
//        Button1A = gamepad1.a;
//        Button1X = gamepad1.x;
//    }
//
//    void yellow_logic() {
//        if (gamepad1.right_bumper && !Button1RB) yellow_On(1);
//        if (gamepad1.left_stick_button && !Button1LSB) {
//            downCatch = true;
//            yellow_On(1);
//        }
//
//        Button1RB = gamepad1.right_bumper;
//        Button1LSB = gamepad1.left_stick_button;
//    }
//
//    void yellow_On(int change) {
//        NowMode = 1;
//        yellow_count += change;
//        if (yellow_count < 0) yellow_count += yellow_step;
//
//        if (yellow_count % yellow_step == 1) {
//            slideTarget = slide_ready;
//            armTarget = arm_ready;
//            wrist_position = 0;
//            wristCombo(wrist_ready, 0);
//            clawCombo(claw_Close, intake_off);
//            catching = true;
//            downCatch = false;
//            if (change == -1) {
//                slideTarget = slidePosNow;
//            }
//        } else if (yellow_count % yellow_step == 2) {
//            catching = true;
//            if (!downCatch) {
//                armTarget = arm_catch;
//                wristCombo(wrist_down, wrist_position);
//                catching = false;
//            }
//            clawCombo(claw_Close, intake_on);
//        } else if (yellow_count % yellow_step == 3) {
//            catching = false;
//            downCatch = false;
//            slideTarget = slide_ready;
//            armTarget = arm_ready;
//            wristCombo(wrist_wall, 0);
//            clawCombo(claw_Close, intake_off);
//        } else if (yellow_count % yellow_step == 4) {
//            slideTarget = slide_basket;
//            armTarget = arm_basket;
//            wristCombo(wrist_basket, 0);
//        } else if (yellow_count % yellow_step == 0) {
//            clawCombo(claw_Close, -intake_on * 0.5);
//            catching = false;
//        }
//    }
//
//    void hang_logic() {
//        if (gamepad1.y && !Button1Y) hang_On(1);
//        Button1Y = gamepad1.y;
//    }
//
//    void hang_On(int change) {
//        NowMode = 3;
//        hang_count += change;
//        if (hang_count < 0) hang_count += hang_step;
//
//        if (hang_count % hang_step == 1) {
//            slideTarget = slide_wall;
//            armTarget = arm_wall;
//            wristCombo(wrist_wall, 0);
//            clawCombo(claw_bigger, intake_on);
//            catching = false;
//        } else if (hang_count % hang_step == 2) {
//            clawCombo(claw_Close, intake_off);
//        } else if (hang_count % hang_step == 3) {
//            armTarget = arm_hang;
//            wristCombo(wrist_hang, 0);
//            clawCombo(claw_Close, intake_off);
//        } else if (hang_count % hang_step == 4) {
//            slideTarget = slide_hang;
//        } else if (hang_count % hang_step == 0) {
//            clawCombo(claw_bigger, intake_off);
//            slideTarget = slide_wall;
//        }
//    }
//
//    void hang_robot_logic() {
//        if (gamepad1.b && !Button1B) hang_robot_On(7, 1);
//        Button1B = gamepad1.b;
//    }
//
//    void hang_robot_On(int all, int change) {
//        NowMode = 2;
//        hang_robot_count += change;
//        if (hang_robot_count < 0) hang_robot_count += all;
//
//        if (hang_robot_count % all == 1) {
//            slideTarget = slide_robot;
//            armTarget = arm_robot;
//            wristCombo(wrist_wall, 0);
//            clawCombo(claw_Close, intake_off);
//            downCatch = false;
//            catching = false;
//            isHangingMode = true;
//        } else if (hang_robot_count % all == 2) {
//            slideTarget = 49.5;
//            armTarget = 65;
//        } else if (hang_robot_count % all == 3) {
//            slideTarget = slide2floor_down;
//            armTarget = 65;
//        } else if (hang_robot_count % all == 4) {
//            slideTarget = slide3floor;
//            armTarget = 80;
//        } else if (hang_robot_count % all == 5) {
//            slideTarget = slide3floor;
//            armTarget = 110;
//        } else if (hang_robot_count % all == 6) {
//            laststep = true;
//            armTarget = -46;
//        }
//    }
//
//    void intakeout_logic() {
//        if (gamepad1.left_bumper && !Button1LB) intakeout_On();
//        Button1LB = gamepad1.left_bumper;
//    }
//
//    void intakeout_On() {
//        intakeout_count += 1;
//
//        if (intakeout_count % 2 == 1) {
//            Left.setPower(-intake_on);
//            Right.setPower(-intake_on);
//        } else {
//            Left.setPower(intake_off);
//            Right.setPower(intake_off);
//        }
//    }
//
//    public void robotStop() {
//
//    }
//}





