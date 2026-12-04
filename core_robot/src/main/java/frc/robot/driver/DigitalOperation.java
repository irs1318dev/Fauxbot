package frc.robot.driver;

import frc.lib.driver.IOperation;

public enum DigitalOperation implements IOperation
{
    ExampleA,
    ExampleB,

    // GarageDoor operations:

    GarageDoor,

    // Forklift operations: 

    ForkliftUp,
    ForkliftDown,

    // Elevator operations:

    ElevatorButton1,
    ElevatorButton2,
    ElevatorButton3,
    ElevatorButton4,
    ElevatorButton5,

    // Printer operations:

    PrinterPenDown,
    PrinterPenUp,

    // Shooter operations:

    ShooterSpinButton,
    ShooterFireButton,
}
