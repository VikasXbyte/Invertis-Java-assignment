// Name: Vikas Gangwar
// Student's id = BCS2026637
// Assignment 7 - Task 2
public class task02 { 
public static void main(String[] args) { 
// Time Complexity: O(N^2) where N = 10 
int steps = 0; 
for (int i = 1; i <= 10; i++) { 
for (int j = 1; j <= 10; j++) { 
steps++; 
} 
} 
System.out.println("Steps: " + steps);
}
}