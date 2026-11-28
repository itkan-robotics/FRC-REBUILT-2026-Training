// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;
import frc.robot.util.PhoenixUtil;

//zoya was here!!!


public class ShooterSubsystem extends SubsystemBase {

  private TalonFX bottomShooter = new TalonFX(ShooterConstants.bottomMotorPort);
  private TalonFX rightShooter = new TalonFX(ShooterConstants.rightMotorPort);
  private TalonFX leftShooter = new TalonFX(ShooterConstants.leftMotorPort);

  TalonFXConfiguration config = new TalonFXConfiguration();

  final VelocityVoltage m_request = new VelocityVoltage(0).withSlot(0);
  /** Creates a new ShooterSubsystem. */
  public ShooterSubsystem() {

    rightShooter.setControl(new Follower(bottomShooter.getDeviceID(), MotorAlignmentValue.Opposed));

    leftShooter.setControl(new Follower(bottomShooter.getDeviceID(), MotorAlignmentValue.Aligned));

    Slot0Configs slot0 = config.Slot0;
    slot0.kS = ShooterConstants.kS;
    slot0.kV = ShooterConstants.kV;
    slot0.kA = ShooterConstants.kA;
    slot0.kG = ShooterConstants.kG;
    slot0.kP = ShooterConstants.kP;
    slot0.kI = ShooterConstants.kI;
    slot0.kD = ShooterConstants.kD;

    PhoenixUtil.tryUntilOk(5, () -> bottomShooter.getConfigurator().apply(config));
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void setShooterMotors(int speed) {
    bottomShooter.set(speed);
    //bottom shooter is very important, so we set the other two to follow it
  }

  public Command setShooterVelocity(double velocity) {
    return run(
        () -> {
          bottomShooter.setControl(m_request.withVelocity(velocity));
        });
  }

  public Command shooterDefaultCommand() {
    return run(
        () -> {
          setShooterMotors(0);
        });
  }
}

//shooter code 
