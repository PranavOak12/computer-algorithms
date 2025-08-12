public class ass1p6 {
//     Given an M*N matrix in which each row and each column is sorted in ascending order, write a
// method to find an element.
    static boolean searchinmatrix(int[][] matrix,int target)
    {
        boolean ansfound = false;
        int row = 0;
        int col = matrix[0].length-1;
        while(true)
        {
            if(col < 0 || col >= matrix[0].length || row < 0 || row >= matrix.length)
            {
                break;
            }
            if(matrix[row][col] == target)
            {
                ansfound = true;
                break;
            }
            else if(matrix[row][col] > target)
            {
                col--;
            }
            else if(matrix[row][col] < target)
            {
                row++;
            }
        }
        return ansfound;
    }
}

/*
 * | Strategy                         | Time Complexity                       | Notes               |
| -------------------------------- | ------------------------------------- | ------------------- |
| Brute-force scan                 | O(m × n)                              | Very slow           |
| Row-wise binary search           | O(m × log n)                          | Not bad             |
| Staircase search (top-right)     | O(m + n)                              | Optimal in practice |  start at top right and take decisions based on value of target and value of top right if target big go down if target small go left eliminates one row and col at a time  
| Binary search first row & column | O(log m + log n + r + c)              | Smart hybrid        |
| **Divide and conquer**           | ✅ **Best asymptotically** (see below) | More complex       |
with divide and conquer we can divide matrix in 4 qudrants and eliminate 1 quadrant every time 
if matrix is square we should use staircase search and if its not its big rectangal talll or wide we can use divide and conquer we can only eliminate 1 part of quadrant in it 
*/