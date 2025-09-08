import java.time.LocalDateTime;
import java.util.*;
import java.io.*;
import java.math.*;

class Main {


    public static void main(String[] args) {
        // keep this function call here
        //Scanner s = new Scanner(System.in);
        //System.out.print(StringChallenge("oneonepluseightnine"));
        //char[] s = {'o', 'l', 'l', 'e', 'H'};
        //System.out.println(s);
        //reverseString(s);
        //System.out.println(s);
        //String Snew = "a-code-false";
        //System.out.println(reverseStrTwo("abcdef", 2));

        // System.out.println(toCamelCase("test-string-one"));

        // System.out.println(duplicateCounter("aabBcde"));
        // System.out.println(persistence(999));
        //System.out.println(titleToNumber("FXSHRXW"));
        //System.out.println(reverseVowels("IceCreAm"));
        //System.out.println(order("Re4ct A3 L1king D2ing"));

        Sorting sort = new Sorting();
        int[] list = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Basic Bubble Sort: " + Arrays.toString(sort.bubbleSort(list)));
        System.out.println("Improved Bubble Sort: " + Arrays.toString(sort.bubblerSort(list)));
        System.out.println("Basic Selection Sort: " + Arrays.toString(sort.selectionSort(list)));
        System.out.println("Improved Selection Sort: " + Arrays.toString(sort.selectionSorter(list)));
        System.out.println("Basic Insertion Sort : "+ Arrays.toString(sort.insertionSort(list)));
        //sort.quickSort(list, 0, -1);
        System.out.println("Basic Quick Sort: " + Arrays.toString(list));
    }

}