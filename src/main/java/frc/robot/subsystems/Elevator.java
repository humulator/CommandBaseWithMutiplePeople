// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Elevator extends SubsystemBase {
  /** Creates a new Elevator. */ 
  TalonFX elevator = new TalonFX(2);

  public Elevator() {
    TalonFXConfiguration elevatorConfig = new TalonFXConfiguration();
    elevatorConfig.CurrentLimits.StatorCurrentLimit = 40;
    elevatorConfig.CurrentLimits.SupplyCurrentLimit = 40;
    elevatorConfig.Voltage.PeakForwardVoltage = 6;
    elevatorConfig.Voltage.PeakReverseVoltage = 6;

    elevatorConfig.Slot0.kA = 0;
    elevatorConfig.Slot0.kV = 0.12;
    elevatorConfig.Slot0.kS = 0;
    elevatorConfig.Slot0.kG = 0.5;

    elevatorConfig.Slot0.kP = 0.1;
    elevatorConfig.Slot0.kI = 0;
    elevatorConfig.Slot0.kD = 0;

    elevator.getConfigurator().apply(elevatorConfig);

    
  }


  public void setPosition(double rotations) {
    elevator.setControl(new MotionMagicVoltage(rotations));
  }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
