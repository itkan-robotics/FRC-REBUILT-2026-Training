// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ConveyorSubsystem extends SubsystemBase {
  private TalonFX conveyor = new TalonFX(0);
  private TalonFXConfiguration conveyorConfig = new TalonFXConfiguration();
  /** Creates a new ConveyorSubsystem. */
  public ConveyorSubsystem() {
    conveyorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    conveyorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    conveyor.getConfigurator().apply(conveyorConfig);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public Command runConveyorCommand() {
    return run(() -> conveyor.set(1));
  }

  public Command conveyorDefault() {
    return run(() -> conveyor.set(0));
  }
}
