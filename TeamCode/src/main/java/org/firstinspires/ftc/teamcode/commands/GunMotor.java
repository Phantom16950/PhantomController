package org.firstinspires.ftc.teamcode.commands;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import java.util.Collections;
import java.util.Set;

public class GunMotor implements Command {
    private DcMotorEx gun;
    private DcMotorEx preGun;
    private LinearOpMode opMode;
    private byte i = 0;
    private byte g = 0;
    public GunMotor(LinearOpMode opMode) {
        this.opMode = opMode;
        gun = opMode.hardwareMap.get(DcMotorEx.class, "siska");
        preGun = opMode.hardwareMap.get(DcMotorEx.class, "pre-siska");
    }

    @Override
    public Set<Object> requirements() {
        return Set.of(gun);
    }

    @Override
    public int priority() {
        return 0;
    }

    @Override
    public InterruptedBehavior interruptedBehavior() {
        return InterruptedBehavior.END;
    }

    @Override
    public ConflictBehavior conflictBehavior() {
        return ConflictBehavior.QUEUE;
    }

    @Override
    public BlockedBehavior blockedBehavior() {
        return BlockedBehavior.QUEUE;
    }

    @Override
    public void start() {

    }

    @Override
    public boolean done() {
        return opMode.isStopRequested();

    }

    @Override
    public void execute() {

        if (opMode.gamepad1.a) {
            if (i == -76) {
                i = 0;
            } else if (i == 0) {
                i = -76;
            }

            opMode.sleep(350);        }

        if (i == -76) {
            if (g == -76) {
                preGun.setPower(-1);
            }
            gun.setPower(-0.925);
        } else  if (i == 0) {
            gun.setPower(0);
        }
        if (g == 0){
            if (i == -76) {
                waitMs(1800).schedule();
                g = -76;
            }
            preGun.setPower(0);
        } else if (i == 0) {
            g = 0;
        }
    }

    @Override
    public void end(EndCondition endCondition) {
        gun.setPower(0);
        preGun.setPower(0);
        i = 0;
        g = 0;
    }

}
