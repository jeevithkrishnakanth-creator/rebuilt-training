package frc.robot.intake;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class IntakeConfig {
    public static final TalonFXConfiguration deployMotorConfig = new TalonFXConfiguration();
    public static final TalonFXConfiguration rollerMotorConfig = new TalonFXConfiguration();

    static {
        deployMotorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: determine positive direction
        rollerMotorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: detemine positive direction
        deployMotorConfig.CurrentLimits.StatorCurrentLimit = 80.0;
        rollerMotorConfig.CurrentLimits.StatorCurrentLimit = 80.0;
        deployMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        rollerMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        deployMotorConfig.Feedback.SensorToMechanismRatio = IntakeConst.GEAR_RATIO;
        deployMotorConfig.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
        deployMotorConfig.SoftwareLimitSwitch.ForwardSoftLimitThreshold = IntakeConst.MAX_ANGLE;
        deployMotorConfig.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
        deployMotorConfig.SoftwareLimitSwitch.ReverseSoftLimitThreshold = IntakeConst.MIN_ANGLE;
    }
}
