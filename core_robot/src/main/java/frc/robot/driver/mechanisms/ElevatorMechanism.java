package frc.robot.driver.mechanisms;

import javax.inject.Singleton;
import javax.management.timer.Timer;

import com.google.inject.Inject;

import frc.lib.controllers.PIDHandler;
import frc.lib.driver.IDriver;
import frc.lib.mechanisms.IMechanism;
import frc.lib.robotprovider.IAnalogInput;
import frc.lib.robotprovider.IEncoder;
import frc.lib.robotprovider.IMotor;
import frc.lib.robotprovider.IRobotProvider;
import frc.lib.robotprovider.ITimer;
import frc.lib.robotprovider.RobotMode;
import frc.robot.ElectronicsConstants;
import frc.robot.HardwareConstants;
import frc.robot.TuningConstants;
import frc.robot.driver.DigitalOperation;

@Singleton 
public class ElevatorMechanism implements IMechanism {

    private final IDriver driver;
    private final IMotor elevatorMotor;
    private final IEncoder encoder;

    private final PIDHandler pidHandler;

    private double elevatorHeight;

    private double targetPosition;

    @Inject
    public ElevatorMechanism(IDriver driver, IRobotProvider robotProvider, ITimer timer) {
        this.driver = driver;
        this.elevatorMotor = robotProvider.getTalon(ElectronicsConstants.ELEVATOR_MOTOR_PWM_CHANNEL);
        this.encoder = robotProvider.getEncoder(ElectronicsConstants.ELEVATOR_ENCODER_SENSOR_IO_CHANNEL_A, ElectronicsConstants.ELEVATOR_ENCODER_SENSOR_IO_CHANNEL_B); 

        this.pidHandler = new PIDHandler(
            TuningConstants.ELEVATOR_MOTOR_KP,
            TuningConstants.ELEVATOR_MOTOR_KI,
            TuningConstants.ELEVATOR_MOTOR_KD,
            TuningConstants.ELEVATOR_MOTOR_KF,
            TuningConstants.ELEVATOR_MOTOR_KS,
            TuningConstants.ELEVATOR_MOTOR_MIN_POWER,
            TuningConstants.ELEVATOR_MOTOR_MAX_POWER, 
            timer);

        this.elevatorHeight = 0;

        this.targetPosition = 0;
    }

    @Override
    public void readSensors() {
        this.elevatorHeight = this.encoder.getDistance();
    }

    @Override
    public void update(RobotMode mode) {
        if (this.driver.getDigital(DigitalOperation.ElevatorButton1)) {
            this.targetPosition = HardwareConstants.ELEVATOR_FLOOR_ONE_HEIGHT;
        }
        else if (this.driver.getDigital(DigitalOperation.ElevatorButton2)) {
            this.targetPosition = HardwareConstants.ELEVATOR_FLOOR_TWO_HEIGHT;
        }
        else if (this.driver.getDigital(DigitalOperation.ElevatorButton3)) {
            this.targetPosition = HardwareConstants.ELEVATOR_FLOOR_THREE_HEIGHT;
        }
        else if (this.driver.getDigital(DigitalOperation.ElevatorButton4)) {
            this.targetPosition = HardwareConstants.ELEVATOR_FLOOR_FOUR_HEIGHT;
        }
        else if (this.driver.getDigital(DigitalOperation.ElevatorButton5)) {
            this.targetPosition = HardwareConstants.ELEVATOR_FLOOR_FIVE_HEIGHT;
        }

        this.elevatorMotor.set(this.pidHandler.calculatePosition(this.targetPosition, this.elevatorHeight));
    }

    @Override
    public void stop() {
        this.elevatorMotor.set(0);
    }

}
