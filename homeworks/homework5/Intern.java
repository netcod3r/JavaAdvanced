package homeworks.homework5;

public class Intern extends Employee
{

    public Intern(String name, int age, double baseSalary, Position pos)
    {
        super(name, age, baseSalary, pos);
    }
    @Override
    public double computeSalary()
    {
        return baseSalary * 0;
    }
}
