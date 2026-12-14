package frc.robot.intake;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
    private final TalonFX deployMotor = new TalonFX(IntakeConst.DEPLOY_MOTOR_ID);
    private final TalonFX rollerMotor = new TalonFX(IntakeConst.ROLLER_MOTOR_ID);

    public IntakeSubsystem() {
        deployMotor.getConfigurator().apply(IntakeConfig.deployMotorConfig);
        rollerMotor.getConfigurator().apply(IntakeConfig.rollerMotorConfig);
        deployMotor.setPosition(IntakeConst.MAX_ANGLE);
    }

    /**
     * Moves the rollers
     *
     * @param speed (frac) speed to move the rollers at
     */
    void moveRollerSpeed(double speed) {
        rollerMotor.set(speed);
    }

    /** Starts the rollers at their speed */
    void rollersOn() {
        moveRollerSpeed(IntakeConst.ROLLER_SPEED);
    }

    /** Stops the rollers */
    void rollersOff() {
        moveRollerSpeed(0);
    }

    /** Starts the rollers at their reverse speed */
    void rollersReverse() {
        moveRollerSpeed(-IntakeConst.REVERSE_ROLLER_SPEED);
    }
}
