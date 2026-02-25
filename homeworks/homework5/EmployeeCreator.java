package homeworks.homework5;

public class EmployeeCreator
{
    public static Employee createEmployee(String name, int age, double baseSalary, Position pos)
    {
        return switch(pos){
            case INTERN -> new Intern(name, age, baseSalary, pos);
            case DEVELOPER -> new Developer(name, age, baseSalary, pos);
            case SUPERVISOR -> new Supervisor(name, age, baseSalary, pos);
            case MANAGER -> new Manager(name, age, baseSalary, pos);
            default -> new Intern(name, age, baseSalary, pos);
        };
    }
}
