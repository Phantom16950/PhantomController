package org.firstinspires.ftc.teamcode.sample;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.ArrayList;
import java.util.List;

public class OpModeSampleLimelight extends LinearOpMode {
    private Limelight3A limelight3A;
    private IMU imu;
    private Shooter shooter;
    private Capturer capturer;
    private DcMotorEx lf, rf, lb, rb, shoot, capture;
    private Base base;
    double[] currentCoordinates = new double[3];
    ElapsedTime timer = new ElapsedTime();
    LLResult result;
    boolean isDropped = false;
    List<double[]> detectionsOfPollens = new ArrayList<>();
    double pixelsToInchesCoefficient = 1;
    double centerX = 72, centerY = 72;
    byte side = 0;
    @Override
    public void runOpMode() throws InterruptedException {
        // инициализация механизмов
        shooter = new Shooter(shoot);
        capturer = new Capturer(capture);
        imu = hardwareMap.get(IMU.class, "imu");
        limelight3A = hardwareMap.get(Limelight3A.class, "limelight");
        base = new Base(lf, rf, lb, rb);
        shooter.init();
        limelight3A.setPollRateHz(100);
        limelight3A.start();
        limelight3A.pipelineSwitch(0);

        /*
        pipline:
        0 - apriltag
        1 - pollen
         */
        waitForStart();
        timer.reset();
        if (opModeIsActive()) {
            currentCoordinates = base.getCoordinates();
            result = limelight3A.getLatestResult();
            // получаем координаты с камеры и усредняем с координатами от одометрии
            if (result != null && result.isValid()) {
                Pose3D botpose = result.getBotpose();
                if (botpose != null) {
                    currentCoordinates[0] = botpose.getPosition().x + currentCoordinates[0] / 2;
                    currentCoordinates[1] = botpose.getPosition().y + currentCoordinates[1] / 2;
                    currentCoordinates[2] = imu.getRobotYawPitchRollAngles().getYaw() + currentCoordinates[2] / 2;
                }
            }
            // двигаемся к точке запуска
            base.moveTo(56,13,90);
            shooter.shoot();
            sleep(500);
            //проверяем перевернулось ли, если результат есть - не перевернулось
            result = limelight3A.getLatestResult();
            if (result == null || !result.isValid()){
                isDropped = true;
            }
            // двигаемся к саду
            base.moveTo(7.9,11.1,270);
            // захватываем из сада
            capturer.capture();
            // если сброшен идем на другую сторону, иначе запускаем с той же стороны
            if (isDropped){
                base.moveTo(59.7,113.1,270);
                side = 1;
            }
            else{
                base.moveTo(56,13,90);
            }
            // cбрасываем сброшенность
            isDropped = false;
            // запускаем
            shooter.shoot();
            while(timer.milliseconds() > 7000){
                // проверяем на сброшенность
                limelight3A.pipelineSwitch(0);
                result = limelight3A.getLatestResult();
                if (result == null || !result.isValid()){
                    isDropped = true;
                }
                // ноль стартовая сторона один противоположная
                if (isDropped && side == 0){
                    side = 1;
                } else if (isDropped && side == 1) {
                    side = 0;
                }
                if (side == 1){
                    // подъезжаем на точку поиска пыльцы
                    base.moveTo(24,118,0);
                    // ищем по камере пыльцу
                    findPollens();
                    for (double[] detected : detectionsOfPollens){
                        base.moveTo(detected[0], detected[1], base.tetra);
                        capturer.capture();
                    }
                    // перемещаемся на точку запуска и запускаем
                    base.moveTo(59.7,113.1,270);
                    shooter.shoot();
                } else if (side == 0) {
                    // аналогично
                    base.moveTo(20,27,0);
                    findPollens();
                    for (double[] detected : detectionsOfPollens){
                        base.moveTo(detected[0], detected[1], base.tetra);
                        capturer.capture();
                    }
                    base.moveTo(56,13,90);
                    shooter.shoot();
                }
            }
            //паркуемся
            base.moveTo(10,94,0);

        }
    }
    private void findPollens(){
        limelight3A.pipelineSwitch(1);
        result = limelight3A.getLatestResult();
        if (result != null && result.isValid()) {
            List<LLResultTypes.DetectorResult> detections = result.getDetectorResults();
            for(LLResultTypes.DetectorResult result : detections){
                double[] res = new double[2];
                res[0] = result.getTargetXPixels() * pixelsToInchesCoefficient;
                res[1] = result.getTargetYPixels() * pixelsToInchesCoefficient;
                if (res[0] < centerX && res[1] < centerY ){
                    detectionsOfPollens.add(res);
                }
            }
        }
    }
    private class Base {
        private double x, y, tetra;

        private Base(DcMotorEx... motors) {
        }

        private void moveTo(double x, double y, double tetra) {
        }

        private void init() {
        }

        private double[] getCoordinates() {
            return new double[3];
        }

        private void changeCoordinates() {
        }
    }

    private class Shooter {
        private Shooter(DcMotorEx... motors) {
        }

        private void init() {
        }

        private void shoot() {
        }
    }
    private class Capturer {
        private Capturer(DcMotorEx... motors) {
        }

        private void init() {
        }

        private void capture() {
        }
    }

}
