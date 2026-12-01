package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

public class RobotBal2026{

    @TeleOp(name = "Bal Trandafir ")
    public class BalTrandafirFTC extends LinearOpMode {

        private DcMotor leftFront;
        private DcMotor rightFront;
        private DcMotor leftBack;
        private DcMotor rightBack;

        private DcMotor slideMotor;
        private Servo clawServo;

        private static final int SLIDE_MIN_TICKS = 0;
        private static final int SLIDE_MAX_TICKS = 1500;
        private static final double SLIDE_POWER_UP = 0.35;
        private static final double SLIDE_POWER_DOWN = 0.25;

        private static final double CLESTE_DESCHIS = 0.75;
        private static final double CLESTE_INCHIS  = 0.25;

        @Override
        public void runOpMode() {

            leftFront = hardwareMap.get(DcMotor.class, "left_front");
            rightFront = hardwareMap.get(DcMotor.class, "right_front");
            leftBack   = hardwareMap.get(DcMotor.class, "left_back");
            rightBack  = hardwareMap.get(DcMotor.class, "right_back");

            slideMotor = hardwareMap.get(DcMotor.class, "slide_motor");
            clawServo  = hardwareMap.get(Servo.class, "claw_servo");

            leftFront.setDirection(DcMotor.Direction.REVERSE);
            leftBack.setDirection(DcMotor.Direction.REVERSE);
            rightFront.setDirection(DcMotor.Direction.FORWARD);
            rightBack.setDirection(DcMotor.Direction.FORWARD);

            slideMotor.setDirection(DcMotor.Direction.FORWARD);

            leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            slideMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

            slideMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            slideMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

            clawServo.setPosition(CLESTE_DESCHIS);

            telemetry.addLine("Robot pregatit! Asigura-te ca slide-ul e jos de tot.");
            telemetry.update();

            waitForStart();

            while (opModeIsActive()) {

                double drive = -gamepad1.left_stick_y * 0.6;
                double turn  =  gamepad1.right_stick_x * 0.5;

                double leftPower  = drive + turn;
                double rightPower = drive - turn;

                leftFront.setPower(leftPower);
                leftBack.setPower(leftPower);
                rightFront.setPower(rightPower);
                rightBack.setPower(rightPower);

                int currentPos = slideMotor.getCurrentPosition();

                if (gamepad1.dpad_up && currentPos < SLIDE_MAX_TICKS) {
                    slideMotor.setPower(SLIDE_POWER_UP);
                } else if (gamepad1.dpad_down && currentPos > SLIDE_MIN_TICKS) {
                    slideMotor.setPower(-SLIDE_POWER_DOWN);
                } else {
                    slideMotor.setPower(0.0);
                }

                if (gamepad1.a) {
                    clawServo.setPosition(CLESTE_INCHIS);
                } else if (gamepad1.b) {
                    clawServo.setPosition(CLESTE_DESCHIS);
                }

                telemetry.addData("Pozitie Slide (ticks)", currentPos);
                telemetry.addData("Pozitie Cleste", clawServo.getPosition());
                telemetry.update();
            }
        }
    }













































}
