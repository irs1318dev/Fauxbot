package frc.robot.driver;

public enum OperationContext
{
    General,
    Awesome,
    Forklift,
    GarageDoor,
    Elevator;

    public static OperationContext getDefault()
    {
        return General;
    }
}
