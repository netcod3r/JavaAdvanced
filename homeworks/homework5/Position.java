package homeworks.homework5;

public enum Position
{
    INTERN,
    DEVELOPER,
    SUPERVISOR,
    MANAGER;

    private static Position[] positions = values();
    public static Position getPositionByIndex(int index)
    {
        if (index < 0 || index >= positions.length)
            index = 0;
        return positions[index];
    }
}