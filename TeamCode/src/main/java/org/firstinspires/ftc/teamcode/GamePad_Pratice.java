package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public class GamePad_Pratice extends OpMode {

    @Override
    public void init(){

    }

    @Override
    public void loop(){
        // 50 times per sec
        double speedRight = gamepad1.left_stick_x;
        double speedForward = -gamepad1.left_stick_y/ 2.0;


        telemetry.addData("x",gamepad1.left_stick_x);
        telemetry.addData("y",speedForward);
        telemetry.addData("a",gamepad1.a);

    }

}
