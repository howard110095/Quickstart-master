package org.firstinspires.ftc.teamcode.pedroPathing;

import static com.arcrobotics.ftclib.util.MathUtils.clamp;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import static org.firstinspires.ftc.teamcode.pedroPathing.RobotConstants.*;


@Configurable
@TeleOp(name = "TeleMode", group = "Linear OpMode")
public class TeleMode extends RobotBase {
    public static double for_testing_1 = 0, for_testing_2 = 0, for_testing_3 = 0;   //0.53 0.94
    public boolean wasB = false;

    @Override
    public void robotInit() {
    }

    @Override
    protected void robotInitLoop() {
    }

    @Override
    public void robotStart() {
        follower.startTeleopDrive();
    }

    @Override
    public void robotLoop() {
//        if (!wasB && gamepad1.b) {
//            telemetry.addData("tx", limelight.getTxError());
//            telemetry.addData("ty", limelight.getTyError());
//            telemetry.addData("ta", limelight.getTaError());
//            telemetry.update();
//        }
//        wasB = gamepad1.b;


        // 底盤遙控
        double axial = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double yaw = gamepad1.right_stick_x * 0.6 + (gamepad1.right_trigger - gamepad1.left_trigger) * 0.25;
        follower.update();
        follower.setTeleOpDrive(axial*0.3, lateral*0.3, -yaw*0.5, true);


        // 顯示數據
        telemetry.addData("Pose", follower.getPose());
        telemetry.addData("X", follower.getPose().getX());
        telemetry.addData("Y", follower.getPose().getY());
        telemetry.addData("Heading", follower.getPose().getHeading());
        telemetry.update();
    }

    public void robotStop() {
    }
}




