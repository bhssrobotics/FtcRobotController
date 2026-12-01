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
    private boolean isAgitatorForwards = true;
    private boolean launchingShort = false;

    public BasicBot_Launcher(HardwareMap hwMap) {
        flywheel = hwMap.get(DcMotor.class, "flywheel");
        shooterIntake = hwMap.get(DcMotorEx.class, "shooterIntake");

        flywheel.setDirection(DcMotor.Direction.REVERSE);
        flywheel.setPower(0);
        flywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        //sleep(250);


        shooterIntake.setDirection(DcMotor.Direction.REVERSE);
        shooterIntake.setPower(0);
        shooterIntake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


    }

    private void setFlywheelSpeed(double speed) { //method to set flywheel speed
        flywheel.setPower(speed);
    }

    private void setShooterIntakeSpeed(double speed) { //method to set shooter intake
        shooterIntake.setPower(speed);
    }



    void launchShort()
    {
        launchingShort = true;
    }
    void launchLong()
    {
        launchingShort = false;
    }

    //Set motors for different parts of launcher for each state




        boolean readyToLaunch ()
        {
            return state == 0;
        }
        boolean isWarmingUp ()
        {
            return state == 1;
        }

        int getState ()
        {
            return state;
        }
    }

