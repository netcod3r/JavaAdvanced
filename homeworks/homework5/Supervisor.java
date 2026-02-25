package homeworks.homework5;

public class Supervisor extends Employee
{

    public Supervisor(String name, int age, double baseSalary, Position pos)
    {
        super(name, age, baseSalary, pos);
    }

    @Override
    public double computeSalary()
    {
        return baseSalary * 1.15;
    }
    
}
