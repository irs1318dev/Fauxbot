package frc.robot.driver.mechanisms;

import javax.inject.Singleton;

import com.google.inject.Inject;

import frc.lib.driver.IDriver;
import frc.lib.mechanisms.IMechanism;
import frc.lib.robotprovider.DoubleSolenoidValue;
import frc.lib.robotprovider.IDoubleSolenoid;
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
public class ShooterMechanism implements IMechanism {

    private final IDriver driver;
    private final ITalonSRX hoodMotor;
    private final ITalonSRX flywheelMotor;
    private final IDoubleSolenoid kickerSolenoid;

    @Inject
    public ShooterMechanism(IDriver driver, IRobotProvider robotProvider) {
        this.driver = driver;
        this.hoodMotor = robotProvider.getTalonSRX(ElectronicsConstants.SHOOTER_HOODMOTOR_CANID);
        this.flywheelMotor = robotProvider.getTalonSRX(ElectronicsConstants.SHOOTER_FLYWHEELMOTOR_CANID);
        this.kickerSolenoid = robotProvider.getDoubleSolenoid(
            PneumaticsModuleType.PneumaticsControlModule,
            ElectronicsConstants.SHOOTER_KICKERSOLENOID_FORWARD_PCMCHANNEL,
            ElectronicsConstants.SHOOTER_KICKERSOLENOID_REVERSE_PCMCHANNEL);

        this.hoodMotor.setControlMode(TalonSRXControlMode.Position);
        this.hoodMotor.setSensorType(TalonSRXFeedbackDevice.QuadEncoder);
        this.hoodMotor.setPIDF(
            TuningConstants.SHOOTER_HOODMOTOR_KP,
            TuningConstants.SHOOTER_HOODMOTOR_KI,
            TuningConstants.SHOOTER_HOODMOTOR_KD,
            TuningConstants.SHOOTER_HOODMOTOR_KF,
            0);
        this.flywheelMotor.setControlMode(TalonSRXControlMode.Velocity);
        this.flywheelMotor.setSensorType(TalonSRXFeedbackDevice.QuadEncoder);
        this.flywheelMotor.setPIDF(
            TuningConstants.SHOOTER_FLYWHEELMOTOR_KP,
            TuningConstants.SHOOTER_FLYWHEELMOTOR_KI,
            TuningConstants.SHOOTER_FLYWHEELMOTOR_KD,
            TuningConstants.SHOOTER_FLYWHEELMOTOR_KF,
            1);
    }

    @Override
    public void readSensors() {
        
    }

    @Override
    public void update(RobotMode mode) {
        this.hoodMotor.set((this.driver.getAnalog(AnalogOperation.ShooterHoodAnglePosition) + 1) * 45);
        if (this.driver.getDigital(DigitalOperation.ShooterSpinButton)) {
            this.flywheelMotor.set(200);
        }
        else {
            this.flywheelMotor.set(0);
        }
        if (this.driver.getDigital(DigitalOperation.ShooterFireButton)) {
            this.kickerSolenoid.set(DoubleSolenoidValue.Forward);
        }
        else {
            this.kickerSolenoid.set(DoubleSolenoidValue.Reverse);
        }
    }

    @Override
    public void stop() {
        this.hoodMotor.set(0);
        this.flywheelMotor.set(0);
        this.kickerSolenoid.set(DoubleSolenoidValue.Off);
    }

}
