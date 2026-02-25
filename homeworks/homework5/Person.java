package homeworks.homework5;

public class Person
{
    private String name;
    public String getName() { return name; }
    private int age;

    public Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public String getDetails()
    {
        return "Name: " + name + "\nAge: " + age;
    }
}