package frc.robot.driver.mechanisms;

import javax.inject.Singleton;

import com.google.inject.Inject;

import frc.lib.driver.IDriver;
import frc.lib.mechanisms.IMechanism;
import frc.lib.robotprovider.DoubleSolenoidValue;
import frc.lib.robotprovider.IDoubleSolenoid;
import frc.lib.robotprovider.IMotor;
import frc.lib.robotprovider.IRobotProvider;
import frc.lib.robotprovider.ITalonSRX;
import frc.lib.robotprovider.PneumaticsModuleType;
import frc.lib.robotprovider.RobotMode;
import frc.lib.robotprovider.TalonSRXControlMode;
import frc.lib.robotprovider.TalonSRXFeedbackDevice;
import frc.robot.ElectronicsConstants;
import frc.robot.TuningConstants;
import frc.robot.driver.AnalogOperation;
import frc.robot.driver.DigitalOperation;

@Singleton 
public class PrinterMechanism implements IMechanism{

    private final IDriver driver;
    private final ITalonSRX xMotor;
    private final ITalonSRX yMotor;
    private final IDoubleSolenoid pen;

    @Inject
    public PrinterMechanism(IDriver driver, IRobotProvider robotProvider) {
        this.driver = driver;
        this.xMotor = robotProvider.getTalonSRX(0);
        this.yMotor = robotProvider.getTalonSRX(1);
        this.pen = robotProvider.getDoubleSolenoid(
            PneumaticsModuleType.PneumaticsControlModule,
            ElectronicsConstants.PRINTER_PEN_SOLENOID_FORWARD_PCMCHANNEL,
            ElectronicsConstants.PRINTER_PEN_SOLENOID_REVERSE_PCMCHANNEL);

        this.xMotor.setControlMode(TalonSRXControlMode.Position);
        this.xMotor.setSensorType(TalonSRXFeedbackDevice.QuadEncoder);
        this.xMotor.setPIDF(
            TuningConstants.PRINTER_MOTOR_KP,
            TuningConstants.PRINTER_MOTOR_KI,
            TuningConstants.PRINTER_MOTOR_KD,
            TuningConstants.PRINTER_MOTOR_KF,
            ElectronicsConstants.PRINTER_XMOTOR_PIDSLOT);
        this.yMotor.setControlMode(TalonSRXControlMode.Position);
        this.yMotor.setSensorType(TalonSRXFeedbackDevice.QuadEncoder);
        this.yMotor.setPIDF(
            TuningConstants.PRINTER_MOTOR_KP,
            TuningConstants.PRINTER_MOTOR_KI,
            TuningConstants.PRINTER_MOTOR_KD,
            TuningConstants.PRINTER_MOTOR_KF,
            ElectronicsConstants.PRINTER_YMOTOR_PIDSLOT);
    }

    @Override
    public void readSensors() {
        
    }

    @Override
    public void update(RobotMode mode) {
        this.xMotor.set(
            (this.driver.getAnalog(AnalogOperation.PrinterXMotorPosition) 
            * TuningConstants.PRINTER_INVERT_INPUT
            + TuningConstants.PRINTER_OFFSET_INPUT) 
            * TuningConstants.PRINTER_MULTIPLY_INPUT);
        this.yMotor.set((this.driver.getAnalog(AnalogOperation.PrinterYMotorPosition)
            * TuningConstants.PRINTER_INVERT_INPUT
            + TuningConstants.PRINTER_OFFSET_INPUT) 
            * TuningConstants.PRINTER_MULTIPLY_INPUT);

        if (this.driver.getDigital(DigitalOperation.PrinterPenDown)) {
            this.pen.set(DoubleSolenoidValue.Forward);
        }
        if (this.driver.getDigital(DigitalOperation.PrinterPenUp)) {
            this.pen.set(DoubleSolenoidValue.Reverse);
        }
    }

    @Override
    public void stop() {
        this.xMotor.set(0);
        this.yMotor.set(0);
        this.pen.set(DoubleSolenoidValue.Off);
    }

}