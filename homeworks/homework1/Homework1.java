package homeworks.homework1;
import java.util.Scanner;

//ex 1
class Book
{
    private String title;
    private int numberOfPages;
    public Book(String title, int numberOfPages)
    {
        this.title = title;
        this.numberOfPages = numberOfPages;
    }

    public void getInfo()
    {
        System.out.println("Cartea " + title + " are " + numberOfPages + " pagini");
    }
}

public class Homework1
{
    public static void main(String[] args)
    {
        Book book1 = new Book("The Green Mile",  432);
        Book book2 = new Book("The Lord of the Rings",  1136);
        book1.getInfo();
        book2.getInfo();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduceti un numar pentru ziua saptaminii: ");
        int choice = scanner.nextInt();
        System.out.println("Ziua selectata: " + getWeekdayName(choice) + "\n");
        
        showPerfectSquares(10000);

        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        System.out.println("Suma pe pozitii impare: " + getSum(arr));
        scanner.close();
    }

    //ex 2
    public static String getWeekdayName(int choice)
    {
        return switch (choice) {
            case 1 -> "Luni";
            case 2 -> "Marti";
            case 3 -> "Miercuri";
            case 4 -> "Joi";
            case 5 -> "Vineri";
            case 6 -> "Sambata";
            case 7 -> "Duminica";
            default -> "Zi necunoscuta";
        };
    }

    //ex 3
    public static void showPerfectSquares(int n)
    {
        System.out.println("Patratele perfecte:");
        int i = 1, squareVal;
        while(true)
        {
            squareVal = i * i;
            if (squareVal >  n)
            {
                System.out.println();
                return;
            }
                
            System.out.print(squareVal + " ");
            i++;
        }
    }

    //ex 4
    public static int getSum(int[] arr)
    {
        int sum = 0;
        for(int i = 1; i < arr.length; i += 2)
        {
            sum += arr[i];
        }
        return sum;
    }
}
