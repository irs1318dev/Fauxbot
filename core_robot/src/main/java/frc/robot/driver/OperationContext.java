package frc.robot.driver;

public enum OperationContext
{
    General,
    Awesome,
    Forklift,
    GarageDoor,
    Elevator,
    Printer,
    Shooter;

    public static OperationContext getDefault()
    {
        return General;
    }
}
