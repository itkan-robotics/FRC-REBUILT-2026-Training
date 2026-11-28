package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.util.PhoenixUtil;

public class TransferSubsystem extends SubsystemBase {
  private TalonFX leftTransfer = new TalonFX(15);
  private TalonFX rightTransfer = new TalonFX(43);
  TalonFXConfiguration transferConfig = new TalonFXConfiguration();

  public TransferSubsystem() {
    transferConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    transferConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    transferConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    transferConfig.CurrentLimits.StatorCurrentLimit = 40.0;
    PhoenixUtil.tryUntilOk(5, () -> leftTransfer.getConfigurator().apply(transferConfig));
    PhoenixUtil.tryUntilOk(5, () -> rightTransfer.getConfigurator().apply(transferConfig));
  }

  public void runTransfer(double speed) {
    leftTransfer.set(speed);
    rightTransfer.set(speed);
  }

  public Command runTransferCommand() {
    return run(() -> runTransfer(1));
  }

  public Command stopTransferCommand() {
    return run(() -> runTransfer(0));
  }
}
