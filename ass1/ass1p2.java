import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;


/*
 * Write a method to sort an array of string so that all the anagrams are next to each other.
 */
public class ass1p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        String[] arr = new String[size];
        for(int i = 0;i < size;i++) {
            arr[i] = sc.next();
        }
        Arrays.sort(arr,new Comparator<String> () {
            public int compare(String a,String b) {
                char[] astr = a.toCharArray();
                char[] bstr = b.toCharArray();
                Arrays.sort(astr);
                Arrays.sort(bstr);
                String an = new String(astr);
                String bn = new String(bstr);
                return an.compareTo(bn);
            }
        });
        System.out.println(Arrays.toString(arr));
    }    
}


/*

If result < 0:
→ a comes before b

If result > 0:
→ a comes after b

If result == 0:
→ a and b are considered equal in order

*/