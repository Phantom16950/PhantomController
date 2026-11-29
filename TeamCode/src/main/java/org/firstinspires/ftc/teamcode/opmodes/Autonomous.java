package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.ftccommon.SoundPlayer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous
public class Autonomous extends LinearOpMode{
    DcMotor lf, lb, rf, rb, gun, preGun, inTake;
    @Override
    public void runOpMode() throws InterruptedException {
        lf = hardwareMap.get(DcMotor.class, "lf");
        lb = hardwareMap.get(DcMotor.class, "lb");
        rf = hardwareMap.get(DcMotor.class, "rf");
        rb = hardwareMap.get(DcMotor.class, "rb");

        lf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lb.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rf.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rb.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        rb.setDirection(DcMotorSimple.Direction.REVERSE);

        gun = hardwareMap.get(DcMotor.class, "siska");
        preGun = hardwareMap.get(DcMotor.class, "pre-siska");
        inTake = hardwareMap.get(DcMotor.class, "in-take");

        waitForStart();
        if (opModeIsActive()) {
            lf.setPower(-0.2);
            lb.setPower(-0.2);
            rf.setPower(-0.2);
            rb.setPower(-0.2);
            sleep(700);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
            sleep(200);
            gun.setPower(-0.75);
            sleep(1560);
            preGun.setPower(-1);
            inTake.setPower(-1);
            sleep(4000);
            gun.setPower(0);
            preGun.setPower(0);
            inTake.setPower(0);
            sleep(700);
            lf.setPower(-0.3);
            lb.setPower(-0.3);
            rf.setPower(-0.3);
            rb.setPower(-0.3);
            sleep(700);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
            sleep(700);
            lf.setPower(0.5);
            lb.setPower(0.5);
            rf.setPower(0.5);
            rb.setPower(0.5);
            sleep(700);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
            sleep(1000);
        }
    }
}
