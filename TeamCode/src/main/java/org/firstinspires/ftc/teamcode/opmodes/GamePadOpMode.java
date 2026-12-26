package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.commands.GamePad;
import org.firstinspires.ftc.teamcode.commands.GunMotor;
import org.firstinspires.ftc.teamcode.commands.PreGunMotor;
import org.firstinspires.ftc.teamcode.commands.InTake;

@TeleOp
public class GamePadOpMode extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        Scheduler.reset();
        GamePad pad = new GamePad(this);
        GunMotor gunMotor = new GunMotor(this);
        PreGunMotor preGunMotor = new PreGunMotor(this);
        InTake claim = new InTake(this);
        Command com = parallel(parallel(pad), parallel(gunMotor, preGunMotor, claim));
        waitForStart();
        Scheduler.schedule(com);
        while (opModeIsActive()) {
            Scheduler.execute();
            telemetry.update();
        }
    }
}