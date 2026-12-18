// Name: Vikas Gangwar
// Student's id = BCS2026637
// Assignment 5 - Task 2
public class task02 { 
public static void main(String[] args) { 
int[] arr = {12, 45, 7, 33, 21}; 
int sum = 0; 
int largest = arr[0]; 
for (int num : arr) { 
sum += num; 
if (num > largest) { 
largest = num; 
} 
} 
System.out.println("Sum: " + sum); 
System.out.println("Largest: " + largest); 
}
}