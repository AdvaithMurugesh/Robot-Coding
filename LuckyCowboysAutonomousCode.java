package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous(name = "LuckyCowboysAutonomousCode", group = "Autonomous")
public class LuckyCowboysAutonomousCode extends LinearOpMode {

    private DcMotorEx ShootingMotor;
    private DcMotorEx IntakeMotor;
    private CRServo BallServo;

    @Override
    public void runOpMode() {
        ShootingMotor = hardwareMap.get(DcMotorEx.class, "ShootingMotor");
        ShootingMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        ShootingMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        IntakeMotor = hardwareMap.get(DcMotorEx.class, "IntakeMotor");
        IntakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        IntakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        BallServo = hardwareMap.get(CRServo.class, "BallServo");

        waitForStart();

        if (opModeIsActive()) {
            ShootingMotor.setPower(0.51);
            IntakeMotor.setPower(1.0);
            BallServo.setPower(1);
            
            sleep(30000);
            
            ShootingMotor.setPower(0);
            IntakeMotor.setPower(0);
            BallServo.setPower(0);
        }
    }
}
