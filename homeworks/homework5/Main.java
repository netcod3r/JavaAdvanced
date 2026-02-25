package homeworks.homework5;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        int n = 0;
        final int TARGET_N = 5;
        Scanner scanner = new Scanner(System.in);
        while (n < 5)
        {
            System.out.print("Introduceti numarul de angajati (>" + TARGET_N + "): ");
            n = scanner.nextInt();
        }

        String name;
        int age;
        double baseSalary;
        Position pos;
        System.out.println("Introduceti datele pentru angajati prin spatiu (name, age, baseSalary, position)");
        System.out.println("Exista urmatoarele pozitii (Se scrie indexul saul textul complet)");
        Position[] positions = Position.values();
        for(int i = 0; i < positions.length; i++)
        {
            System.out.println(i + " " + positions[i]);
        }

        Employee[] staff = new Employee[n];
        for(int i = 0; i < n; i++)
        {
            System.out.print("Angajat " + (i + 1) + ": ");
            name = scanner.next();
            age = scanner.nextInt();
            baseSalary = scanner.nextDouble();
            pos = handlePositionInput(scanner.next());
            staff[i] = EmployeeCreator.createEmployee(name, age, baseSalary, pos);
        }
        System.out.println("Payroll total este: " + getTotalPayroll(staff));
        System.out.print("Introduceti numele angajatului pentru cautare: ");
        String tempName = scanner.next();
        Employee foundEmployee = searchEmployeeByName(tempName, staff);
        if (foundEmployee != null)
            System.out.println(foundEmployee.getDetails() + "\nSalariu calculat: " + foundEmployee.computeSalary());
        else
            System.out.println("Employee not found.");

        Employee tempEmployee = getEmployeeHighestComputedSalary(staff);
        System.out.println("\nAngajat cu cel mai mare salariu este " + tempEmployee.getName() + 
            " cu salariu calculat " + tempEmployee.computeSalary());
        
        scanner.close();
    }

    public static double getTotalPayroll(Employee[] staff)
    {
        double sum = 0.0;
        for(Employee e : staff)
        {
            sum += e.computeSalary();
        }
        return sum;
    }
    
    public static Employee searchEmployeeByName(String name, Employee[] staff)
    {
        for(int i = 0; i < staff.length; i++)
        {
            if (staff[i].getName().equals(name))
                return staff[i];
        }
        return null;
    }

    public static Employee getEmployeeHighestComputedSalary(Employee[] staff)
    {
        int maxIndex = 0;
        for(int i = 1; i < staff.length; i++)
        {
            if (staff[i].computeSalary() > staff[maxIndex].computeSalary())
                maxIndex = i;
        }
        return staff[maxIndex];
    }

    public static Position handlePositionInput(String input)
    {
        Position pos;
        try
        {
            pos = Position.valueOf(input);
        }
        catch (Exception e)
        {
            try
            {
                int posIndex = Integer.parseInt(input);
                pos = Position.getPositionByIndex(posIndex);
            }
            catch (Exception e1)
            {
                pos = Position.values()[0];
            }
        }
        return pos;
    }
}
