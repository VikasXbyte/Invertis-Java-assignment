// Name: Vikas Gangwar
// Student's id = BCS2026637
// Assignment 7 - Task 3
public class task03 {
public static void main(String[] args) { 
// Time Complexity: O(log N) where N = 1024 
int n = 1024; 
int steps = 0; 
while (n > 1) { 
n /= 2; 
steps++; 
} 
System.out.println("Halving steps: " + steps);
}    
}