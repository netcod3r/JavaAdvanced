package homeworks.homework5;

public class Developer extends Employee
{

    public Developer(String name, int age, double baseSalary, Position pos)
    {
        super(name, age, baseSalary, pos);
    }
    
    @Override
    public double computeSalary()
    {
        return baseSalary * 1.10;
    }
}
