package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class TeamMemberPractice extends OpMode {

    boolean initDone;

    @Override
    public void init() {
        initDone = true;
        telemetry.addData("init", initDone);
    }

    @Override
    public void loop() {
        telemetry.addData("init", initDone);
    }
}



