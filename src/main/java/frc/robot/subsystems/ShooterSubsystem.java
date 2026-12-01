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
import frc.robot.util.PhoenixUtil;

public class ShooterSubsystem extends SubsystemBase {
  private TalonFX bottomShooter = new TalonFX(22);
  private TalonFX leftShooter = new TalonFX(21);
  private TalonFX rightShooter = new TalonFX(13);
  private final VelocityVoltage request = new VelocityVoltage(0).withSlot(0);
  private TalonFXConfiguration shooterConfig = new TalonFXConfiguration();

  /** Creates a new ShooterSubsystem. */
  public ShooterSubsystem() {
    rightShooter.setControl(new Follower(bottomShooter.getDeviceID(), MotorAlignmentValue.Opposed));
    leftShooter.setControl(new Follower(bottomShooter.getDeviceID(), MotorAlignmentValue.Aligned));
    Slot0Configs slot0 = shooterConfig.Slot0;
    slot0.kS = 0.3;
    slot0.kV = 0.12;
    slot0.kA = 0;
    slot0.kG = 0;
    slot0.kP = 0.37;
    slot0.kI = 0;
    slot0.kD = 0;

    PhoenixUtil.tryUntilOk(5, () -> bottomShooter.getConfigurator().apply(shooterConfig));
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void setShooters(double speed) {
    bottomShooter.set(speed);
    leftShooter.set(speed);
    rightShooter.set(speed);
  }

  public Command stopShooters() {
    return run(() -> setShooters(0));
  }

  public Command setShooterVelocityCommand(double velocity) {
    return run(() -> bottomShooter.setControl(request.withVelocity(velocity)));
  }

  public void setShooterVelocity(double velocity) {
    bottomShooter.setControl(request.withVelocity(velocity));
  }

  public double getShooterSpeed(){
    return bottomShooter.getVelocity().getValueAsDouble();
  }
}
