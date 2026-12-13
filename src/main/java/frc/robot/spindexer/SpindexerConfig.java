package frc.robot.spindexer;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class SpindexerConfig {
    /** operational spindexer speed */
    public final double MOTOR_SPEED = 0.5;

    public static final TalonFXConfiguration motorConfig = new TalonFXConfiguration();

    static {
        // Positive velocity pushes fuel into feeder
        motorConfig.MotorOutput.Inverted =
                InvertedValue.Clockwise_Positive; // TODO: determine positive direction
        motorConfig.CurrentLimits.StatorCurrentLimit = 80.0;
        motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;
    }
}
