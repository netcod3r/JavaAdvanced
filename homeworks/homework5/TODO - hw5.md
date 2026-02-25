You are designing a Human Resources (HR) system for a tech company. You need to manage different types of workers using a multi-level inheritance hierarchy to ensure code reuse and logical structure.

Project Requirements

1. [x] Foundation (Enums & Grandparent Class)
Create an enum Position with the values: INTERN, DEVELOPER, SUPERVISOR, MANAGER.
Create a class Person with private fields: String name, int age.Create a constructor to initialize these fields and a public String getDetails() method.

2. [x] The Middle Tier (Employee Class)
Create Employee which extends Person.
Add private fields: double baseSalary, 
Position pos.Constructor: Must use super() to pass name/age to the Person constructor.
Method Logic: Create public double computeSalary() that returns baseSalary.
Override: Override getDetails() to include salary and position (using super.getDetails()).

3. [x] Specialized SubclassesCreate four classes: Intern, Developer, Supervisor, and Manager (all extending Employee).
Override computeSalary() in each:
Intern: Returns baseSalary (prints "Learning...").
Developer: Returns baseSalary * 1.10.
Supervisor: Returns baseSalary * 1.15.
Manager: Returns baseSalary * 1.25.

4. [x] Data Input and Array ManagementIn your Main class, ask the user to input the number of employees ($n$).
Constraint: $n$ must be at least 5. If it's less, ask again.Create a simple array: Employee[] staff = new Employee[n];
Use a loop and Scanner to read data for each employee (Name, Age, Base Salary, and Position).
Based on the position entered, instantiate the correct subclass (e.g., if the user enters "MANAGER", create a new Manager(...)).

5. [x] Processing and Search ProblemsOnce the array is full, write logic to solve the following:
Total Payroll: Calculate and print the sum of all computed salaries in the company.
The Search: Ask the user for a specific Name. Search the array and:If found: Print their full details and their computed salary.If not found: Print "Employee not found."
Highest Earner: Find and print the name of the employee with the highest computed salary.