package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.RevHubIMU;
import com.pedropathing.revhub.localizers.ThreeWheelIMUConfig;
import com.pedropathing.revhub.localizers.ThreeWheelIMULocalizer;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("lf");
        c.frontRightName.set("rf");
        c.backLeftName.set("lb");
        c.backRightName.set("rb");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static ThreeWheelIMUConfig localizerConfig = new ThreeWheelIMUConfig(c -> {
        c.leftEncoderName.set("lf");
        c.rightEncoderName.set("rb");
        c.strafeEncoderName.set("lb");
        c.imuName.set("imu");
        c.imu.set(new RevHubIMU(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP
        )));
        c.leftPodY.set(7.078982070420297);
        c.rightPodY.set(-5.802540630966214);
        c.strafePodX.set(-7.365106499264013);
        c.forwardTicksToInches.set(0.0029399157531461114);
        c.strafeTicksToInches.set(0.0029449659488312166);
        c.turnTicksToRadians.set(0.002784114553040903);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.REVERSE);
        c.strafeEncoderDirection.set(Encoder.FORWARD);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.31419910056796674);
                Controller secondaryTranslationalForward = Controller.proportional(0.11608817210527336);
                Controller primaryTranslationalLateral = Controller.proportional(0.6862856097620927);
                Controller secondaryTranslationalLateral = Controller.proportional(0.25356419491786675);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013539682124374872));
                c.brake.set(Controller.proportionalFeedforward(0.011508729805718642));

                c.headingFeedback.set(Controller.proportional(2.1617008529405575));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05251527647455108, 0.008229899390813616));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06420983378337095, 0.08991275336411249));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0026348933774799146, 0.00143576921546795));

                c.maxAchievableForwardVelocity.set(72.93485911048495);
                c.maxAchievableStrafeVelocity.set(50.39178630002668);
                c.naturalForwardDeceleration.set(28.227266223668757);
                c.naturalStrafeDeceleration.set(65.85320853162965);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(new ThreeWheelIMULocalizer(h, Constants.localizerConfig),
                new Mecanum(h, Constants.drivetrainConfig),
                new Foresight(Constants.foresightConfig));
        //return null;
    }
}