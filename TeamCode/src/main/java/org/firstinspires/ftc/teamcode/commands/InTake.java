package org.firstinspires.ftc.teamcode.commands;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.bylazar.field.Line;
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
public class InTake implements Command {
    private DcMotorEx inTake;
    private LinearOpMode opMode;
    private byte t = 0;

    public InTake(LinearOpMode opMode) {
        this.opMode = opMode;
        inTake = opMode.hardwareMap.get(DcMotorEx.class, "in-take");
    }

    @Override
    public Set<Object> requirements() {
        return Set.of(inTake);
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

        if (opMode.gamepad2.x) {
            if (t == -76) {
                t = 0;
            } else if (t == 0) {
                t = -76;
            }
            waitMs(200).schedule();
        }

        if (opMode.gamepad2.y) {
            if (t == 76) {
                t = 0;
            } else if (t == 0) {
                t = 76;
            }
            waitMs(200).schedule();
        }

        if (t == -76) {
            inTake.setPower(-1);
        } else  if (t == 76) {
            inTake.setPower(1);
        } else  if (t == 0) {
            inTake.setPower(0);
        }
//

    }

    @Override
    public void end(EndCondition endCondition) {
        inTake.setPower(0);
        t = 0;

    }
}
