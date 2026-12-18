// Name: Vikas Gangwar
// Student's id =BCS2026637
// Assignment 9 - Task 2
public class task02 {
    public static void main(String[] args) { 
int[][] m = { 
{1, 2, 3}, 
{4, 5, 6}, 
{7, 8, 9} 
}; 
for (int j = 0; j < 3; j++) { 
int colSum = 0; 
for (int i = 0; i < 3; i++) { 
colSum += m[i][j]; 
} 
System.out.println("Column " + (j + 1) + " sum: " + colSum); 
} 
}
}
