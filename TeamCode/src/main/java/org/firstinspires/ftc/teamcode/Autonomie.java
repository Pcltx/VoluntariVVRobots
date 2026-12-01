package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import util.VVGamepad;

public class Autonomie {


    @TeleOp(name = "tabor")
    public static class gabi extends LinearOpMode {
        public enum cazuri {
            HOME,
            SHOOT_PREP,
            TRANSFER,
            INTAKE,
            INTAKE_FLOARE,
        }

        public static VVGamepad g1;
        public static cazuri cazCurent = cazuri.HOME;

        public static DcMotor intake, transfer;
        public static Servo flo, trans;

        @Override
        public void runOpMode() throws InterruptedException {

            intake = hardwareMap.get(DcMotor.class, "mamaie");
            transfer = hardwareMap.get(DcMotor.class, "tataie");

            flo = hardwareMap.get(Servo.class, "ivascu1");
            trans = hardwareMap.get(Servo.class, "ivascu2");
            g1 = new VVGamepad(gamepad1);

            while (opModeInInit()) {

            }

            waitForStart();
            while (opModeIsActive()) {

                switch (cazCurent) {

                    case HOME:
                        intake.setPower(0);
                        transfer.setPower(0);
                        flo.setPosition(0);
                        trans.setPosition(0);
                        if (g1.right_trigger.pressed) cazCurent = cazuri.INTAKE;
                        if (g1.left_trigger.pressed) cazCurent = cazuri.INTAKE_FLOARE;
                        if (g1.left_bumper.pressed) cazCurent = cazuri.SHOOT_PREP;
                        break;

                    case INTAKE:
                        intake.setPower(1);
                        transfer.setPower(0.5);
                        break;

                    case INTAKE_FLOARE:
                        intake.setPower(1);
                        transfer.setPower(0.5);
                        flo.setPosition(0.3);
                        break;

                    case SHOOT_PREP:
                        intake.setPower(0);
                        transfer.setPower(0);
                        if (g1.right_trigger.pressed) cazCurent = cazuri.TRANSFER;
                        break;

                    case TRANSFER:
                        intake.setPower(1);
                        transfer.setPower(1);
                        trans.setPosition(0.7);
                        break;


                }
            }
        }
    }
}