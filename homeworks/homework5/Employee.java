package homeworks.homework5;



public class Employee extends Person
{
    protected double baseSalary;
    private Position position;
    public Employee(String name, int age, double baseSalary, Position pos)
    {
        super(name, age);
        this.baseSalary = baseSalary;
        this.position = pos;
    }

    public double computeSalary()
    {
        return baseSalary;
    }

    @Override
    public String getDetails()
    {
        return super.getDetails() + "\nSalariu de baza: " + baseSalary + "\nPozitia: " + position;
    }
}
