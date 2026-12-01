package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import util.VVMotor;

    @TeleOp(name = "RobotConfigTeleOp")
    public class ConfigTeleOp extends LinearOpMode {

        public static VVMotor fatast,fatadr, spatest, spatedr;
        public static VVMotor intake, transfer, flowerLift;

        @Override
        public void runOpMode() {


            fatast = new VVMotor(hardwareMap.get(DcMotorEx.class, "fatast"));
            fatadr = new VVMotor(hardwareMap.get(DcMotorEx.class, "fatadr"));
            spatest = new VVMotor(hardwareMap.get(DcMotorEx.class, "spatest"));
            spatedr = new VVMotor(hardwareMap.get(DcMotorEx.class, "spatedr"));


            intake     = new VVMotor(hardwareMap.get(DcMotorEx.class, "intake"));
            transfer   = new VVMotor(hardwareMap.get(DcMotorEx.class, "transfer"));
            flowerLift = new VVMotor(hardwareMap.get(DcMotorEx.class, "flowerLift"));


            fatast.setDirection(DcMotorSimple.Direction.REVERSE, false);
            fatadr.setDirection(DcMotorSimple.Direction.FORWARD, false);
            spatest.setDirection(DcMotorSimple.Direction.REVERSE, false);
           spatedr.setDirection(DcMotorSimple.Direction.FORWARD, false);

            intake.setDirection(DcMotorSimple.Direction.FORWARD, false);
            transfer.setDirection(DcMotorSimple.Direction.FORWARD, false);
            flowerLift.setDirection(DcMotorSimple.Direction.FORWARD, false);


            fatast.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            fatadr.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            spatest.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
           spatedr.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

            intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            transfer.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            flowerLift.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


            waitForStart();

            while (opModeIsActive()) {

                String status;

                    intake.setPower(-0.7);
                    transfer.setPower(-0.7);
                    status = "REVERSE";

                    intake.setPower(0);
                    transfer.setPower(0);


                        intake.setPower(0.85);
                        transfer.setPower(0.8);

                        intake.setPower(0);
                        transfer.setPower(0);
                    }
                        intake.setPower(0.85);
                        transfer.setPower(0.8);

                        intake.setPower(0);
                        transfer.setPower(0);

                    }
                }





































