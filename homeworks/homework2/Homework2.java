package homeworks.homework2;

import java.util.Arrays;

public class Homework2 
{
    public static void main(String[] args)
    {
        int[] arr = { 8, -5, 1, 3, 0, 25, -9};
        int[] arrSorted = { -5, -5, 2, 3, 9, 25};
        int searchValue1 = 0;
        int searchValue2 = 31;
        //Testari:
        System.out.println("Valoare minima: " + min(arr));
        System.out.println("A doua valoare minima(versiunea1): " + secondMinVersion1(arr)); 
        System.out.println("A doua valoare minima(versiunea2): " + secondMinVersion2(arr)); 
        System.out.println("Indexul la valoarea " + searchValue1 + ": " + findIndex(arr, searchValue1));
        System.out.println("Indexul la valoarea " + searchValue2 + ": " + findIndex(arr, searchValue2));
        System.out.println("Este sortat: " + isSorted(arr));
        Arrays.sort(arrSorted);
        System.out.println("Este sortat: " + isSorted(arrSorted));
    }

    //ex 1
    public static int min(int[] arr)
    {
        if (arr.length == 0)
            return -1;
        int val = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if (val > arr[i])
                val = arr[i];
        }
        return val;
    }

    //ex 1 Optional (Version1)
    public static int secondMinVersion1(int[] arr)
    {
        if (arr.length == 0)
            return -1;
        if (arr.length == 1)
            return arr[0];

        int[] tempArr = arr.clone();
        Arrays.sort(tempArr);
        
        return tempArr[1];
    }

    //ex 1 Optional (Version2)
    public static int secondMinVersion2(int[] arr)
    {
        if (arr.length == 0)
            return -1;
        if (arr.length == 1)
            return arr[0];
        int firstMin, secondMin;
        if (arr[0] < arr[1])
        {
            firstMin = arr[0];
            secondMin = arr[1];
        }
        else
        {
            firstMin = arr[1];
            secondMin = arr[0];
        }
        for(int i = 2; i < arr.length; i++)
        {
            if (arr[i] < firstMin)
            {
                secondMin = firstMin;
                firstMin = arr[i];
            }
            else if (arr[i] < secondMin)
            {
                secondMin = arr[i];
            }
        }
        return secondMin;
    }

    //ex 2
    public static int findIndex(int[] arr, int nr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if (nr == arr[i])
                return i;
        }
        return -1;
    }

    //ex 3
    public static boolean isSorted(int[] arr)
    {
        if (arr.length <= 1)
            return true;
        if (arr[0] > arr[arr.length - 1])
        {
            for(int i = 1; i < arr.length; i++)
            {
                if (arr[i - 1] < arr[i])
                    return false;
            }
        }
        else
        {
            for(int i = 1; i < arr.length; i++)
            {
                if (arr[i - 1] > arr[i])
                    return false;
            }
        }
        return true;
    }
}
