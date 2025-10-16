package lab_files;

import java.util.Scanner;

class student {
	String USN, Name;
	int[] credits, marks;
	
	void accept_details() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Usn: ");
		USN = sc.nextLine();
		
		System.out.print("Enter Name: ");
		Name = sc.nextLine();
		
		System.out.print("Enter Number of Subjects: ");
		int n = sc.nextInt();
		
		credits = new int[n];
		marks = new int[n];
		
		for(int i=0; i<n;i++) {
			System.out.print("Enter credits for subjects" +(i+1) + ": ");
			credits[i] = sc.nextInt();
			
			System.out.print("Enter marks for subject"+ (i+1)+ ": ");
			marks[i] = sc.nextInt();
		}
		sc.close();
	}
	
	void displayDetails() {
		System.out.println("USN: "+USN);
		System.out.println("Name: "+Name);
		
		for(int i = 0; i<credits.length; i++) {
			System.out.println("Subject "+ (i+1) + ": credits = " + credits[i]+", marks = "+ marks[i]);
		}
	}
	
	double calculate_SGPA() {
		int total_credits = 0;
		double total_points = 0;
		
		for(int i = 0; i<credits.length; i++) {
			int gp = (marks[i]>=90)? 10 :
					 (marks[i]>=80)? 9 :
					 (marks[i]>=70)? 8 :
					 (marks[i]>=60)? 7 :
					 (marks[i]>=50)? 6 :
					 (marks[i]>=40)? 5 : 0;
			total_points += gp * credits[i];
			total_credits += credits[i];
		}
		return total_credits == 0 ? 0: total_points/total_credits;
	}
}

public class SGPA {
	public static void main(String[] args) {
		student s= new student();
		s.accept_details();
		s.displayDetails();
		System.out.println("SGPA: \n" + s.calculate_SGPA());
	}
}