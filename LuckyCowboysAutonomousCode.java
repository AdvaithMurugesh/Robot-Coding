package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "LuckyCowboysAutonomousCode", group = "Autonomous")
public class LuckyCowboysAutonomousCode extends LinearOpMode {

    private DcMotorEx ShootingMotor;
    private DcMotorEx IntakeMotor;
    private CRServo BallServo;

    private DcMotor LeftMotor;
    private DcMotor RightMotor;

    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {
        ShootingMotor = hardwareMap.get(DcMotorEx.class, "ShootingMotor");
        ShootingMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        ShootingMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        IntakeMotor = hardwareMap.get(DcMotorEx.class, "IntakeMotor");
        IntakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        IntakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        BallServo = hardwareMap.get(CRServo.class, "BallServo");

        LeftMotor = hardwareMap.get(DcMotor.class, "LeftMotor");
        RightMotor = hardwareMap.get(DcMotor.class, "RightMotor");

        LeftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        RightMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        LeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();
        runtime.reset();

        if (opModeIsActive()) {
            ShootingMotor.setPower(0.525);
            while (opModeIsActive() && runtime.seconds() < 5.0) {
                telemetry.addData("Phase", "Shooter Spin-Up Only");
                telemetry.addData("Time", "%.1f s", runtime.seconds());
                telemetry.update();
            }

            IntakeMotor.setPower(1.0);
            BallServo.setPower(-1.0);

            while (opModeIsActive() && runtime.seconds() < 25.0) {
                telemetry.addData("Phase", "Shooting & Intaking");
                telemetry.addData("Time", "%.1f s", runtime.seconds());
                telemetry.update();
            }

            ShootingMotor.setPower(0);
            IntakeMotor.setPower(0);
            BallServo.setPower(0);

            if (opModeIsActive()) {
                telemetry.addData("Phase", "Driving Backward");
                telemetry.update();
                LeftMotor.setPower(-0.5);
                RightMotor.setPower(0.45);
                sleep(400);
            }

            if (opModeIsActive()) {
                telemetry.addData("Phase", "Driving Forward");
                telemetry.update();
                LeftMotor.setPower(0.45);
                RightMotor.setPower(-0.45);
                sleep(400);
            }

            LeftMotor.setPower(0);
            RightMotor.setPower(0);
        }
    }
}
