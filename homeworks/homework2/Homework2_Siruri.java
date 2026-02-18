package homeworks.homework2;
public class Homework2_Siruri 
{
    public static void main(String[] args)
    {
        String word1 = "cafea";
        String word2 = "ceafa";
        String word3 = "birou";
        String word4 = "cladire";

        String textNum1 = "-591253";
        String textNum2 = "7351";

        String haystack1 = "cadabra";
        String needle1 = "abra";
        String haystack2 = "Ana are mere";
        String needle2 = "mama";

        System.out.println("Primul set de cuvinte e anagrama: " + isAnagram(word1, word2));
        System.out.println("Primul set de cuvinte e anagrama: " + isAnagram(word3, word4));

        System.out.println("Valoare convertita din text in int: " + stringToInt(textNum1));
        System.out.println("Valoare convertita din text in int: " + stringToInt(textNum2));

        System.out.println("Pozitia pentru ac1: " + strStr(haystack1, needle1)); 
        System.out.println("Pozitia pentru ac2: " + strStr(haystack2, needle2)); 
        System.out.println("Functia pentru urmatoarele cazuri e predefinita");
        System.out.println("Pozitia pentru ac1: " + strStrPredefined(haystack1, needle1)); 
        System.out.println("Pozitia pentru ac2: " + strStrPredefined(haystack2, needle2)); 
    }

    //Ex 1
    public static boolean isAnagram(String s1, String s2)
    {
        StringBuilder tempText = new StringBuilder(s2);
        for(int i = 0; i < s1.length(); i++)
        {
            for(int j = 0; j < tempText.length(); j++)
            {
                if (s1.charAt(i) == tempText.charAt(j))
                {
                    tempText.deleteCharAt(j);
                    break;
                }
            }
        }
        return s1.length() == s2.length() && tempText.length() == 0;
    }

    //Ex 2
    public static int stringToInt(String s1)
    {
        if (s1.length() == 0)
            return -1;
        
        int val = 0, startPos = 0, sign = 1;
        if (s1.charAt(0) == '-')
        {
            sign = -1;
            startPos++;
        }
        for(int i = startPos; i < s1.length(); i++)
        {
            val *= 10;
            val += s1.charAt(i) - '0';
        }
        return val * sign;
    }

    //Ex 3
    public static int strStr(String haystack, String needle)
    {
        boolean isSimilar;
        for(int i = 0; i < haystack.length(); i++)
        {
            if (haystack.charAt(i) == needle.charAt(0))
            {
                if (i + needle.length() > haystack.length())
                    return -1;
                isSimilar = true;
                for(int j = 1; j < needle.length(); j++)
                {
                    if (haystack.charAt(i + j) != needle.charAt(j))
                    {
                        isSimilar = false;
                        break;
                    }
                }
                if (isSimilar)
                    return i;
            }
        }
        return -1;
    }

    //Ex 3 cu functia predefinita
    public static int strStrPredefined(String haystack, String needle)
    {
        return haystack.indexOf(needle);
    }
}
