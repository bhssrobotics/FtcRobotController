package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.ElapsedTime;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


//State machine launcher guide
//0 - not launching, nothing is doing anything; 1 - fly wheel is warming up, agitator and intake still doing nothing; 2 - launching, everything working; 3 - turn off agitator and intake

//Initializing things
public class BasicBot_Launcher {

    private DcMotor flywheel = null;
    private DcMotorEx shooterIntake = null;
    private int state = 0; //0 - not launching; 1 - fly wheel is warming up; 2 - launching; 3 - turn off agitator and intake
    private final double SPEED_INTAKE = 1;
    private final double SPEED_FLYWHEEL = 0.5;
    private double currSpeedIntake = 0;
    private double currSpeedFlyWheel = 0;
    public BasicBot_Launcher(HardwareMap hwMap) {

        flywheel = hwMap.get(DcMotor.class, "flywheel");
        shooterIntake = hwMap.get(DcMotorEx.class, "shooterIntake");

        flywheel.setDirection(DcMotor.Direction.REVERSE);
        flywheel.setPower(0);
        flywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        shooterIntake.setDirection(DcMotor.Direction.REVERSE);
        shooterIntake.setPower(0);
        shooterIntake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

    }

    public void turnOnFlyWheel() {
       // if (currSpeedIntake != 0) {
        //    currSpeedFlyWheel = 0;
       // } else {
            currSpeedFlyWheel = SPEED_FLYWHEEL;
       // }
        setFlywheelSpeed(currSpeedFlyWheel);
    }

    public void turnOffFlyWheel() {
       // if (currSpeedFlyWheel != 0) {
            currSpeedFlyWheel = 0;
       // }
        setFlywheelSpeed(currSpeedFlyWheel);

    }

    public void turnOnIntake() {
       // if (currSpeedFlyWheel != 0) {
       //     currSpeedIntake = 0;
       // } else {
            currSpeedIntake = SPEED_INTAKE;
       // }
        setShooterIntakeSpeed(currSpeedIntake);
    }

    public void turnOffIntake() {
       // if (currSpeedIntake != 0) {
            currSpeedIntake = 0;
       // }
        setShooterIntakeSpeed(currSpeedIntake);
    }


    private void setFlywheelSpeed(double speed) { //method to set flywheel speed
        flywheel.setPower(speed);
    }

    private void setShooterIntakeSpeed(double speed) { //method to set shooter intake
        shooterIntake.setPower(speed);
    }

}

