// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.IntakeConstants;
import frc.robot.util.PhoenixUtil;

public class IntakeSubsystem extends SubsystemBase {
  /** Creates a new IntakeSubsystem. */
  private TalonFX leftIntakeMotor = new TalonFX(IntakeConstants.leftMotorPort);
  private TalonFX rightIntakeMotor = new TalonFX(IntakeConstants.rightMotorPort);
  private TalonFX pivotIntakeMotor = new TalonFX(IntakeConstants.pivotMotorPort);

  //COMMENT TO FORCE NEEDING TO PULL CODE DELETE LATER
  //COMMENT THAT WILL NO LONGER CAUSE A MERGE CONFLICT DELETE LATER
  TalonFXConfiguration intakeConfig = new TalonFXConfiguration();
  TalonFXConfiguration pivotConfig = new TalonFXConfiguration();
  final MotionMagicVoltage m_request = new MotionMagicVoltage(0);
  //THIS COMMENT IS A NEW COMPLETELY INNOVATIVE FEATURE TRUST


  public IntakeSubsystem() {
    //intake config
    intakeConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;

    intakeConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    intakeConfig.CurrentLimits.SupplyCurrentLimitEnable = true;
    intakeConfig.CurrentLimits.StatorCurrentLimit = 70;
    intakeConfig.CurrentLimits.SupplyCurrentLimit = 50;

    intakeConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    PhoenixUtil.tryUntilOk(5, () -> leftIntakeMotor.getConfigurator().apply(intakeConfig));

    intakeConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    PhoenixUtil.tryUntilOk(5, () -> rightIntakeMotor.getConfigurator().apply(intakeConfig));
    
    //pivot config
    pivotConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    pivotConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    pivotConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    // set slot 0 gains
    var slot0Configs = pivotConfig.Slot0;
    slot0Configs.kS = 0.25; // Add 0.25 V output to overcome static friction
    slot0Configs.kV = 0.12; // A velocity target of 1 rps results in 0.12 V output
    slot0Configs.kA = 0.01; // An acceleration of 1 rps/s requires 0.01 V output
    slot0Configs.kP = 4.8; // A position error of 2.5 rotations results in 12 V output
    slot0Configs.kI = 0; // no output for integrated error
    slot0Configs.kD = 0.1; // A velocity error of 1 rps results in 0.1 V output

    // set Motion Magic settings
    var motionMagicConfigs = pivotConfig.MotionMagic;
    motionMagicConfigs.MotionMagicCruiseVelocity = 80; // Target cruise velocity of 80 rps
    motionMagicConfigs.MotionMagicAcceleration = 160; // Target acceleration of 160 rps/s (0.5 seconds)
    motionMagicConfigs.MotionMagicJerk = 1600; // Target jerk of 1600 rps/s/s (0.1 seconds)

    pivotIntakeMotor.getConfigurator().apply(pivotConfig);
  }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void setIntakeMotors(int speed){
    leftIntakeMotor.set(speed);
    rightIntakeMotor.set(speed);
  }

  public Command intakeCommand() {
    return run(() -> {
      setIntakeMotors(1);
    });
  }

  public Command outtakeCommand() {
    return run(() -> {
      setIntakeMotors(-1);
    });
  }

  public Command intakeDefaultCommand() {
    return run(() -> {
      setIntakeMotors(0);
    });
  }
  
  public double setIntakePosition(double pos) {
    pivotIntakeMotor.setControl(m_request.withPosition(pos));
    return pos;
  }

  public Command setIntakePositionCommand(double pos) {
    return run (()-> {
      setIntakePosition(pos);
    });
  }

}
