import java.util.Arrays;
import java.util.Scanner;

public class ass1p7 {
    /* A circus is designing a tower routine consisting of people standing atop one another’s shoulders.
For practical and aesthetic reasons, each person must be both shorter and lighter than the person
below him or her. Given the heights and weight of each circus, write a method to compute the largest
possible number of people in such tower. */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        int[][] heightsandwts = new int[n][2];
        for(int i = 0;i < n;i++)
        {
            heightsandwts[i][0] = sc.nextInt();
            heightsandwts[i][1] = sc.nextInt();
        }
        Arrays.sort(heightsandwts,(a,b) -> Integer.compare(a[0],b[0]));
        System.out.println(Arrays.deepToString(heightsandwts));
        int[] lis = new int[n];
        int ans = 1;
        for(int i = n-1;i >= 0;i--)
        {
            lis[i] = 1;
            for(int j = i+1;j < n;j++)
            {
                if(heightsandwts[j][0] > heightsandwts[i][0] && heightsandwts[j][1] > heightsandwts[i][1])
                {
                    lis[i] = Math.max(lis[i],lis[j]+1);
                    ans = Math.max(ans, lis[i]);
                }
            }
        }      
        System.out.println(ans);
    }    
}
