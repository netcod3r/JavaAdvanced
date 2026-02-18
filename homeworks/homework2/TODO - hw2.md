1. [x] De gasit elementul minim din tablou
[x] (Optional) De gasit al doilea element minim din tablou

2. [x] De returnat prima aparitie unui numar nr intr-un tablou
public static int findIndex(int[] arr, int target)
de returnat -1 daca elementul nu exista in tablou

3. [x] De verificat daca elementele tabloului sunt sortate
public static boolean isSorted(int[] arr)

============= Siruri ==========================

1. [x] De verificat daca 2 siruri de caractere sunt anagrame.
Anagrama = contin exact aceleasi simboluri, numai ca in ordine diferita

2. [x] De  returnat reprezentarea numerica a unui sir de caractere (fara functii predefinite)
Validare: Sirul de caractere e garantat sa fie numar. Primul simbol poate fi - daca numarul e negativ, daca e pozitiv prima pozitie va fi o cifra.

3. [x] Ac intr-un car de fan
Se dau 2 siruri needle(ac) si haystack (fan). Se cere de gasit pozitia din care needle se regaseste in haystack.
public int strStr(String haystack, String needle)
exemplu: needle = abra haystack = cadabra, strStr va returna 3
needle = mama, haystack = Ana are mere, strStr va returna -1