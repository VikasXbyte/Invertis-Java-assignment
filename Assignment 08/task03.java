// Name: Vikas Gangwar
// Student's id = BCS2026637
// Assignment 8 - Task 3
public class task03 {
    public static void main(String[] args) { 
int[][] m = { 
{1, 2, 3}, 
{4, 5, 6}, 
{7, 8, 9} 
};  
for (int i = 0; i < 3; i++) { 
int rowSum = 0; 
for (int j = 0; j < 3; j++) { 
rowSum += m[i][j]; 
} 
System.out.println("Row " + (i + 1) + " sum: " + rowSum); 
}
}
}