package frc.robot.driver;

import javax.inject.Singleton;
import java.util.EnumSet;

import frc.lib.driver.*;
import frc.lib.driver.buttons.*;
import frc.lib.driver.descriptions.*;
import frc.robot.*;
import frc.robot.driver.controltasks.*;

@Singleton
public class ButtonMap implements IButtonMap
{
    static
    {
    }

    private static ShiftDescription[] ShiftButtonSchema = new ShiftDescription[]
        {
            new ShiftDescription(
                Shift.DriverDebug,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_SELECT_BUTTON),
            new ShiftDescription(
                Shift.CodriverDebug,
                UserInputDevice.Codriver,
                UserInputDeviceButton.XBONE_LEFT_BUTTON),
            new ShiftDescription(
                Shift.Test1Debug,
                UserInputDevice.Test1,
                UserInputDeviceButton.XBONE_LEFT_BUTTON),
            // new ShiftDescription(
            //     Shift.Test2Debug,
            //     UserInputDevice.Test2,
            //     UserInputDeviceButton.XBONE_LEFT_BUTTON),
        };

    public static AnalogOperationDescription[] AnalogOperationSchema = new AnalogOperationDescription[]
        {
            // Example Analog operation entry:
            // new AnalogOperationDescription(
            //     AnalogOperation.ExampleOne,
            //     UserInputDevice.Driver,
            //     AnalogAxis.XBONE_LSX,
            //     ElectronicsConstants.INVERT_XBONE_LEFT_Y_AXIS,
            //     0.1),
            /*new AnalogOperationDescription(
                AnalogOperation.DriveTrainLeft,
                UserInputDevice.Driver,
                AnalogAxis.XBONE_LSX,
                EnumSet.of(OperationContext.Forklift),
                ElectronicsConstants.INVERT_XBONE_LEFT_Y_AXIS,
                0.1),
            new AnalogOperationDescription(
                AnalogOperation.PrinterXMotorPosition,
                UserInputDevice.Driver,
                AnalogAxis.XBONE_LT,
                EnumSet.of(OperationContext.Printer),
                ElectronicsConstants.INVERT_XBONE_LEFT_Y_AXIS,
                0.1),
            new AnalogOperationDescription(
                AnalogOperation.PrinterYMotorPosition,
                UserInputDevice.Driver,
                AnalogAxis.XBONE_RT,
                EnumSet.of(OperationContext.Printer),
                ElectronicsConstants.INVERT_XBONE_LEFT_Y_AXIS,
                0.1),*/
            new AnalogOperationDescription(
                AnalogOperation.ShooterHoodAnglePosition,
                UserInputDevice.Driver,
                AnalogAxis.XBONE_RSX,
                EnumSet.of(OperationContext.Shooter),
                ElectronicsConstants.INVERT_XBONE_LEFT_Y_AXIS,
                0.1)
        };

    public static DigitalOperationDescription[] DigitalOperationSchema = new DigitalOperationDescription[]
        {
            // Example Digital operation entry:
            // new DigitalOperationDescription(
            //     DigitalOperation.ExampleA,
            //     UserInputDevice.Driver,
            //     UserInputDeviceButton.XBONE_A_BUTTON,
            //     ButtonType.Toggle),
            /*new DigitalOperationDescription(
                DigitalOperation.ForkliftUp,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_LEFT_BUTTON,
                EnumSet.of(OperationContext.Forklift),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ForkliftDown,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_RIGHT_BUTTON,
                EnumSet.of(OperationContext.Forklift),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.GarageDoor,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_LEFT_BUTTON,
                EnumSet.of(OperationContext.GarageDoor),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ElevatorButton1,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_A_BUTTON,
                EnumSet.of(OperationContext.Elevator),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ElevatorButton2,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_B_BUTTON,
                EnumSet.of(OperationContext.Elevator),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ElevatorButton3,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_X_BUTTON,
                EnumSet.of(OperationContext.Elevator),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ElevatorButton4,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_Y_BUTTON,
                EnumSet.of(OperationContext.Elevator),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ElevatorButton5,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_START_BUTTON,
                EnumSet.of(OperationContext.Elevator),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.PrinterPenDown,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_X_BUTTON,
                EnumSet.of(OperationContext.Printer),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.PrinterPenUp,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_Y_BUTTON,
                EnumSet.of(OperationContext.Printer),
                ButtonType.Click),*/
            new DigitalOperationDescription(
                DigitalOperation.ShooterFireButton,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_A_BUTTON,
                EnumSet.of(OperationContext.Shooter),
                ButtonType.Click),
            new DigitalOperationDescription(
                DigitalOperation.ShooterSpinButton,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_B_BUTTON,
                EnumSet.of(OperationContext.Shooter),
                ButtonType.Toggle),
        };

    public static MacroOperationDescription[] MacroSchema = new MacroOperationDescription[]
        {
            // Example Macro operation entry:
            // new MacroOperationDescription(
            //     MacroOperation.ExampleAlpha,
            //     UserInputDevice.Driver,
            //     UserInputDeviceButton.XBONE_RIGHT_BUTTON,
            //     ButtonType.Toggle,
            //     () -> SequentialTask.Sequence(),
            //     new IOperation[]
            //     {
            //         AnalogOperation.ExampleOne,
            //         DigitalOperation.ExampleA,
            //     }),
            /*new MacroOperationDescription(
                MacroOperation.SetForkliftContext,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_LEFT_STICK_BUTTON,
                EnumSet.of(OperationContext.General),
                ButtonType.Toggle,
                () -> new SetOperationContextTask(OperationContext.Forklift)),
            new MacroOperationDescription(
                MacroOperation.SetGarageDoorContext,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_RIGHT_STICK_BUTTON,
                EnumSet.of(OperationContext.General),
                ButtonType.Toggle,
                () -> new SetOperationContextTask(OperationContext.GarageDoor)),
            new MacroOperationDescription(
                MacroOperation.SetElevatorContext,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_LEFT_BUTTON,
                EnumSet.of(OperationContext.General),
                ButtonType.Toggle,
                () -> new SetOperationContextTask(OperationContext.Elevator)),
            new MacroOperationDescription(
                MacroOperation.SetPrinterContext,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_RIGHT_BUTTON,
                EnumSet.of(OperationContext.General),
                ButtonType.Toggle,
                () -> new SetOperationContextTask(OperationContext.Printer)),*/
            new MacroOperationDescription(
                MacroOperation.SetShooterContext,
                UserInputDevice.Driver,
                UserInputDeviceButton.XBONE_START_BUTTON,
                EnumSet.of(OperationContext.General),
                ButtonType.Toggle,
                () -> new SetOperationContextTask(OperationContext.Shooter)),
        };

    @Override
    public ShiftDescription[] getShiftSchema()
    {
        return ButtonMap.ShiftButtonSchema;
    }

    @Override
    public AnalogOperationDescription[] getAnalogOperationSchema()
    {
        return ButtonMap.AnalogOperationSchema;
    }

    @Override
    public DigitalOperationDescription[] getDigitalOperationSchema()
    {
        return ButtonMap.DigitalOperationSchema;
    }

    @Override
    public MacroOperationDescription[] getMacroOperationSchema()
    {
        return ButtonMap.MacroSchema;
    }
}
