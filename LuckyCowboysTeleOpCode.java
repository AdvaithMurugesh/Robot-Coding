package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo; 

@TeleOp(name = "LuckyCowboysTeleOpCode", group = "Linear OpMode")
public class LuckyCowboysTeleOpCode extends LinearOpMode {

    private DcMotor LeftMotor;
    private DcMotor RightMotor;
    private DcMotor IntakeMotor;
    private DcMotor ShootingMotor;
    
    private CRServo LeftServo;
    private CRServo RightServo;
    private CRServo BallServo;

    private boolean IntakeRunning = false;
    private boolean previousTriangleState = false;

    private boolean IntakeReverseRunning = false;
    private boolean previousSquareState = false;

    private boolean ShootingRunning = false;
    private boolean previousXState = false;

    private boolean ServosRunning = false;
    private boolean previousCircleState = false;

    @Override
    public void runOpMode() {
        LeftMotor  = hardwareMap.get(DcMotor.class, "LeftMotor");
        RightMotor = hardwareMap.get(DcMotor.class, "RightMotor");
        IntakeMotor = hardwareMap.get(DcMotor.class, "IntakeMotor");
        ShootingMotor = hardwareMap.get(DcMotor.class, "ShootingMotor");
        
        LeftServo = hardwareMap.get(CRServo.class, "LeftServo");
        RightServo = hardwareMap.get(CRServo.class, "RightServo");
        BallServo = hardwareMap.get(CRServo.class, "BallServo");

        LeftMotor.setDirection(DcMotor.Direction.FORWARD);
        RightMotor.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            double LeftMotorPower = 0.0;
            double RightMotorPower = 0.0;
            double IntakeMotorPower = 0.0;
            double ShootingMotorPower = 0.0;
            
            double LeftServoPower = 0.0;
            double RightServoPower = 0.0;
            double BallServoPower = 0.0;

            if (gamepad1.left_trigger > 0.1) {
                RightMotorPower = 1.0;
            } else if (gamepad1.left_bumper) {
                RightMotorPower = -1.0;
            }

            if (gamepad1.right_trigger > 0.1) {
                LeftMotorPower = 1.0;
            } else if (gamepad1.right_bumper) {
                LeftMotorPower = -1.0;
            }

            boolean currentTriangleState = gamepad1.triangle;
            if (currentTriangleState && !previousTriangleState) {
                IntakeRunning = !IntakeRunning;
                if (IntakeRunning) {
                    IntakeReverseRunning = false;
                }
            }
            previousTriangleState = currentTriangleState;

            boolean currentSquareState = gamepad1.square;
            if (currentSquareState && !previousSquareState) {
                IntakeReverseRunning = !IntakeReverseRunning;
                if (IntakeReverseRunning) {
                    IntakeRunning = false;
                }
            }
            previousSquareState = currentSquareState;

            if (IntakeRunning) {
                IntakeMotorPower = 1.0;
            } else if (IntakeReverseRunning) {
                IntakeMotorPower = -1.0;
            } else {
                IntakeMotorPower = 0.0;
            }

            boolean currentXState = gamepad1.cross;

            if (currentXState && !previousXState) {
                ShootingRunning = !ShootingRunning;
            }
            previousXState = currentXState;

            if (ShootingRunning) {
                ShootingMotorPower = 0.507;
            } else {
                ShootingMotorPower = 0.0;
            }

            boolean currentCircleState = gamepad1.circle;

            if (currentCircleState && !previousCircleState) {
                ServosRunning = !ServosRunning;
            }
            previousCircleState = currentCircleState;

            if (ServosRunning) {
                LeftServoPower = 1.0;   
                RightServoPower = -1.0; 
            } else {
                LeftServoPower = 0.0;   
                RightServoPower = 0.0;
            }

            if (gamepad1.dpad_up) {
                BallServoPower = -1.0;  
            } else if (gamepad1.dpad_down) {
                BallServoPower = 1.0;  
            } else {
                BallServoPower = 0.0;  
            }

            LeftMotor.setPower(LeftMotorPower);
            RightMotor.setPower(RightMotorPower);
            IntakeMotor.setPower(IntakeMotorPower);
            ShootingMotor.setPower(ShootingMotorPower);
            
            LeftServo.setPower(LeftServoPower);
            RightServo.setPower(RightServoPower);
            BallServo.setPower(BallServoPower);

            telemetry.addData("Left Motor Power", LeftMotorPower);
            telemetry.addData("Right Motor Power", RightMotorPower);
            telemetry.addData("Intake Forward", IntakeRunning);
            telemetry.addData("Intake Reverse", IntakeReverseRunning);
            telemetry.addData("Shooting Running", ShootingRunning);
            telemetry.addData("Servos Running", ServosRunning); 
            telemetry.addData("Ball Servo Power", BallServoPower); 
            telemetry.update();
        }
    }
}
