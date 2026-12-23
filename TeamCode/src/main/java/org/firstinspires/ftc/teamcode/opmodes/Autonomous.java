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
            lf.setPower(0.5);
            lb.setPower(0.5);
            rf.setPower(0.5);
            rb.setPower(0.5);
            sleep(3100);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
            sleep(700);
            gun.setPower(-0.95);
            sleep(1800);
            preGun.setPower(-1);
            sleep(3000);
            gun.setPower(0);
            preGun.setPower(0);
            lf.setPower(-0.5);
            lb.setPower(-0.5);
            rf.setPower(-0.5);
            rb.setPower(-0.5);
            sleep(2400);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
            sleep(750);
            lf.setPower(0.5);
            lb.setPower(-0.5);
            rf.setPower(-0.5);
            rb.setPower(0.5);
            sleep(1800);
            lf.setPower(0);
            lb.setPower(0);
            rf.setPower(0);
            rb.setPower(0);
        }
    }
}
