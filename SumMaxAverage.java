
import java.util.Scanner;


public class SumMaxAverage {
    
public static void main(String[] args) {

        
Scanner sc = new Scanner(System.in);

        
System.out.print("Enter array size: ");
       
int n = sc.nextInt();

        
if (n <= 0) {
            
System.out.println("Invalid array size");
            
sc.close();
            
return;
        
}

        
int[] arr = new int[n];

        
int sum = 0;

        
System.out.println("Enter array elements:");

        
for (int i = 0; i < n; i++) {
            
arr[i] = sc.nextInt();
            
sum = sum + arr[i];
        
}

        
int max = arr[0];

        
for (int i = 1; i < n; i++) {
            
if (arr[i] > max) {
                
max = arr[i];
            
}
        
}

        
double average = (double) sum / n;

        
System.out.println("Sum = " + sum);
        
System.out.println("Maximum = " + max);
        
System.out.println("Average = " + average);

        
sc.close();
    
}

}
