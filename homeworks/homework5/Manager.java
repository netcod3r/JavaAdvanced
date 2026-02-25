package homeworks.homework5;

public class Manager extends Employee
{

    public Manager(String name, int age, double baseSalary, Position pos)
    {
        super(name, age, baseSalary, pos);
    }
    
    @Override
    public double computeSalary()
    {
        return baseSalary * 1.25;
    }
}
