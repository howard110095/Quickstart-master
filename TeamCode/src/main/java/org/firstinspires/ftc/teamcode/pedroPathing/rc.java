//package org.firstinspires.ftc.teamcode.pedroPathing;
//
//public class rc {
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
//    public static double slideTarget = 0; //slide Target CM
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
//}
