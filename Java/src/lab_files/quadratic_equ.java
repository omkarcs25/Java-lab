package lab_files;

import java.util.Scanner;

public class quadratic_equ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter coefficient a, b, c: ");
        double a = sc.nextDouble();       
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        
        
        if (a == 0) {
            System.out.println("This is not a quadratic equation (a cannot be zero).");
        } 
        else {
        	double discriminant = b * b - 4 * a * c;
        	 
        	if(discriminant<0) {
        		System.out.println("There are no real solution");
        	}
        	else {
            
        		double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
        		double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
        	 
        		if(discriminant == 0) {
        			System.out.println("There is one real solution: "+ root1);
        		}
        		else {
        			System.out.println("there are two real solutions = " + root1 + " " + root2);
        		} 
        	}
        }

        sc.close();
    }
}
