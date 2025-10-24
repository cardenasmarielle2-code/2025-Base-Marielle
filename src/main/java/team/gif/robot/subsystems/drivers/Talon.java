// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package team.gif.robot.subsystems.drivers;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import team.gif.robot.RobotMap;

public class Talon extends SubsystemBase {
    private TalonSRX SRX;

    /**
     * Creates a new ExampleSubsystem.
     */
    public Talon() {
        SRX = new TalonSRX(RobotMap.TALON_ID);
        SRX.configFactoryDefault();
        SRX.setNeutralMode(NeutralMode.Brake);
    }

    public void MoveSRX(double percentOutput) {
        SRX.set(TalonSRXControlMode.PercentOutput, percentOutput);
    }

}









