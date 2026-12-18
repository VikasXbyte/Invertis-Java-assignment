// Name: Vikas Gangwar
// Student's id = BCS2026637
// Assignment 4 - Task 2 
public class task02 {
public static int fact(int n) { 
int f = 1; 
for (int i = 1; i <= n; i++) { 
f *= i; 
} 
return f; 
} 
public static int nPr(int n, int r) { 
return fact(n) / fact(n - r); 
} 
public static void main(String[] args) {
    System.out.println("5P2 = " + nPr(5, 2));
}
}
