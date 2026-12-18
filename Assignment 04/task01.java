// Name: Vikas Gangwar
// Student's id = BCS2026637
// Assignment 4 - Task 1 
public class task01{ 
public static int fact(int n) { 
int f = 1; 
for (int i = 1; i <= n; i++) { 
f *= i; 
} 
return f; 
} 
public static int nCr(int n, int r) {
    return fact(n) / (fact(r) * fact(n - r)); 
} 
public static void main(String[] args) { 
System.out.println("5C2 = " + nCr(5, 2)); 
}
}
