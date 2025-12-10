package org.firstinspires.ftc.teamcode.pedroPathing;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
@Autonomous
public class testttttt extends OpMode{
    private Limelight3A limelight3a;
    @Override
    public void init(){
        limelight3a = hardwareMap.get(Limelight3A.class,"limelight");
    }

    @Override
    public void start(){
        limelight3a.start();
        limelight3a.pipelineSwitch(2);
    }

    @Override
    public void loop(){
        LLResult llResult = limelight3a.getLatestResult();
//        if (llResult != null && llResult.isValid()) {
//            telemetry.addData("Tx", llResult.getTx());
//            telemetry.addData("Ty", llResult.getTy());
//            telemetry.addData("Ta", llResult.getTa());
//            telemetry.update();
//        }
//        else{
//            telemetry.addData("No","No");
//            telemetry.update();
//        }

        if (llResult != null) {
            telemetry.addData("Current Pipeline", llResult.getPipelineIndex());
            if(llResult.isValid()){
                telemetry.addData("Tx", llResult.getTx());
                telemetry.addData("Ty", llResult.getTy());
                telemetry.addData("Ta", llResult.getTa());
                telemetry.addData("Yes","Yes");
                telemetry.update();
            }
            else{
                telemetry.addData("Yes","No");
                telemetry.update();
            }
        }
        else{
            if(llResult.isValid()){
                telemetry.addData("No","Yes");
                telemetry.update();
            }
            else{
                telemetry.addData("No","No");
                telemetry.update();
            }
        }

    }


}
