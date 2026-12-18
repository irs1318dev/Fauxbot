package frc.robot.mechanisms;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import frc.lib.driver.IDriver;
import frc.lib.mechanisms.IMechanism;
import frc.lib.robotprovider.DoubleSolenoidValue;
import frc.lib.robotprovider.IDigitalInput;
import frc.lib.robotprovider.IMotor;
import frc.lib.robotprovider.IRobotProvider;
import frc.lib.robotprovider.RobotMode;
import frc.robot.driver.DigitalOperation;

@Singleton
public class GarageDoorMechanism implements IMechanism
{
    private final IDriver driver;

    private final IDigitalInput openSensor;
    private final IDigitalInput closedSensor;
    private final IDigitalInput throughBeamSensor;

    private final IMotor motor;

    private boolean garageDoorOpen;
    private boolean garageDoorClosed;
    private boolean garageDoorBlocked;
    private boolean garageDoorOpening;
    private boolean garageDoorClosing;
    
    @Inject
    public GarageDoorMechanism(IDriver driver, IRobotProvider provider)
    {
        this.driver = driver;

        this.openSensor = provider.getDigitalInput(1);
        this.closedSensor = provider.getDigitalInput(2);
        this.throughBeamSensor = provider.getDigitalInput(0);

        this.motor = provider.getTalon(0);

        this.garageDoorClosed = true;
        this.garageDoorOpen = false;
        this.garageDoorBlocked = false;
        this.garageDoorOpening = false;
        this.garageDoorClosing = false;
    }

    @Override
    public void readSensors()
    {
        this.garageDoorClosed = this.closedSensor.get();
        this.garageDoorOpen = this.openSensor.get();
        this.garageDoorBlocked = this.throughBeamSensor.get();
    }

    @Override
    public void update(RobotMode mode)
    {
        if (this.driver.getDigital(DigitalOperation.GarageButton) && this.garageDoorClosed == true)
        {
            this.garageDoorOpening = true;
            this.garageDoorClosed = false;
            this.motor.set(1);
        }
        if (this.garageDoorOpening == true && this.garageDoorOpen == true)
        {
            
        }
    }

    @Override
    public void stop()
    {
        this.motor.set(0.0);
    }
}
