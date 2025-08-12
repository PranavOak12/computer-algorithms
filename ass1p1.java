import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

/*
You are given two sorted array, A and B, where A has a large enough buffer at the end to hold B.
Write a method to merge B into A in sorted order.
without extra space and insert as insert causes shifting which is o(n)
if we have empty space at start we can easilly merge 2 arrays by taking 2 pointers and swapping minimums but we have space at end so we will swap max at the end simple
*/
public class ass1p1 {
    static void swap(int[] arr1,int ind1,int[] arr2,int ind2)
    {
        int temp = arr1[ind1];
        arr1[ind1] = arr2[ind2];
        arr2[ind2] = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] arr1 = new int[n1+n2];
        int[] arr2 = new int[n2];
        for(int i = 0;i < n1;i++)
        {
            arr1[i] = sc.nextInt();
        }
        for(int i = 0;i < n2;i++)
        {
            arr2[i] = sc.nextInt();
        }
        int ptr1 = n1-1;
        int ptr2 = n2-1;
        int writePointer = n1 + n2 - 1;
        while((ptr2 >= 0) && (ptr1 >= 0))
        {
            if(arr1[ptr1] >= arr2[ptr2])
            {
                // swap(arr1, writePointer, arr1, ptr1);
                arr1[writePointer] = arr1[ptr1];
                writePointer--;
                ptr1--;
            }
            else
            {
                // swap(arr1, writePointer, arr2, ptr2);
                arr1[writePointer] = arr2[ptr2];
                writePointer--;
                ptr2--;
            }
            // System.out.println(Arrays.toString(arr1));
            // System.out.println(Arrays.toString(arr2));

        }

        while(ptr2 >= 0)
        {
            // swap(arr1, writePointer, arr2, ptr2);
            arr1[writePointer] = arr1[ptr1];
            writePointer--;
            ptr2--;
            // System.out.println(Arrays.toString(arr1));
            // System.out.println(Arrays.toString(arr2));
        }

        while(ptr1 >= 0)
        {
            // swap(arr1, writePointer, arr1, ptr1);
            arr1[writePointer] = arr2[ptr2];
            writePointer--;
            ptr1--;
            // System.out.println(Arrays.toString(arr1));
            // System.out.println(Arrays.toString(arr2));
        }
    }    
}

//unnecessary to swap values as they wont interfere once written in the back 