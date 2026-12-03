package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
  private TalonFX leftIntakeMotor = new TalonFX(31);
  private TalonFX rightIntakeMotor = new TalonFX(32);
  private TalonFX pivot = new TalonFX(17);
  private static final double pivotDown = 40;
  private static final double pivotUp = 0;
  private MotionMagicVoltage pos = new MotionMagicVoltage(0);
  TalonFXConfiguration intakeConfig = new TalonFXConfiguration();
  TalonFXConfiguration pivotConfig = new TalonFXConfiguration();

  /** Creates a new IntakeSubsystem. */
  public IntakeSubsystem() {
    intakeConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    intakeConfig.CurrentLimits.StatorCurrentLimitEnable = true;
    intakeConfig.CurrentLimits.StatorCurrentLimit = 70.0;
    intakeConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    leftIntakeMotor.getConfigurator().apply(intakeConfig);
    rightIntakeMotor.setControl(
        new Follower(leftIntakeMotor.getDeviceID(), MotorAlignmentValue.Opposed));
    pivotConfig.MotionMagic.MotionMagicCruiseVelocity = 300;
    pivotConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    pivotConfig.Slot0.kP = 1;
    pivotConfig.MotionMagic.MotionMagicAcceleration = 200;

    pivotConfig.SoftwareLimitSwitch.ForwardSoftLimitThreshold = true;
    pivotConfig.SoftwareLimitSwitch.ForwardSoftLimitThreshold = 40;
    pivotConfig.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
    pivotConfig.SoftwareLimitSwitch.ReverseSoftLimitThreshold = 0;
    pivot.getConfigurator().apply(pivotConfig);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void setIntakeMotors(int speed) {
    leftIntakeMotor.set(speed);
    rightIntakeMotor.set(speed);
  }

  public Command intakeCommand() {
    return run(
        () -> {
          setIntakeMotors(1);
        });
  }

  public Command outtakeCommand() {
    return run(
        () -> {
          setIntakeMotors(-1);
        });
  }

  public Command deployPivot() {
    return run(
        () -> {
          pivot.setControl(pos.withPosition(pivotDown));
        });
  }

  public Command reversePivot() {
    return run(
        () -> {
          pivot.setControl(pos.withPosition(pivotUp));
        });
  }

  public Command intakeDefaultCommand() {
    return run(
        () -> {
          setIntakeMotors(0);
        });
  }


  public void setIntakePivot(double pivotAngle) {
      pivot.setControl(pos.withPosition(pivotAngle));

  }
}