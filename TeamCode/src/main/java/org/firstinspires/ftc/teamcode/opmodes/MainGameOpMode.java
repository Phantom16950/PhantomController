package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.commands.GamePad;

@TeleOp
public class MainGameOpMode extends LinearOpMode {
    private DcMotorEx inTake;
    private DcMotorEx gun;
    private DcMotorEx preGun;
    private byte t = 0;
    private byte c = 0;
    private byte i = 0;
    private byte g = 0;

    @Override
    public void runOpMode() throws InterruptedException {
        inTake = hardwareMap.get(DcMotorEx.class, "in-take");
        gun = hardwareMap.get(DcMotorEx.class, "siska");
        preGun = hardwareMap.get(DcMotorEx.class, "pre-siska");
        GamePad pad = new GamePad(this);

        Command padInTake = Command.build().setExecute(
                () -> {
                    if (gamepad2.x) {
                        if (t == -76) {
                            t = 0;
                        } else if (t == 0) {
                            t = -76;
                        }
                    }
                    if (gamepad2.y) {
                        if (t == 76) {
                            t = 0;
                        } else if (t == 0) {
                            t = 76;
                        }
                    }
                }
        ).then(waitMs(200));

        Command padGunMotor = Command.build().setExecute(
                () -> {
                    if (gamepad2.a) {
                        if (i == -76) {
                            i = 0;
                        } else if (i == 0) {
                            i = -76;
                        }
                    }
                }
        ).then(waitMs(200));
        Command inTakeCoscade = conditional(
                () -> (t == -76),
                Command.build().setExecute(() -> { inTake.setPower(-1);}),
                Command.build()
        );
    }
}
