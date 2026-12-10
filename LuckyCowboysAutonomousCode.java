package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous(name = "LuckyCowboysAutonomousCode", group = "Autonomous")
public class LuckyCowboysAutonomousCode extends LinearOpMode {

    private DcMotorEx ShootingMotor;

    @Override
    public void runOpMode() {
        ShootingMotor = hardwareMap.get(DcMotorEx.class, "ShootingMotor");
        ShootingMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        ShootingMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        waitForStart();

        if (opModeIsActive()) {
            ShootingMotor.setPower(0.51);
            sleep(23000);
            ShootingMotor.setPower(0);
        }
    }
}
