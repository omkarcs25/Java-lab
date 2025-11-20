package lab_files;

import java.util.Scanner;

public class Bank {
	// Base account
	static class Account {
		String name;
		int accNo;
		String type;
		double balance;

		Account(String n, int a, String t, double b) {
			name = n;
			accNo = a;
			type = t;
			balance = b;
		}

		void deposit(double amt) {
			if (amt > 0) {
				balance += amt;
				System.out.println("Deposited ₹" + amt);
			} else
				System.out.println("Invalid amount");
		}

		void display() {
			System.out.printf("%s Acc#%d (%s) Balance: ₹%.2f%n", name, accNo, type, balance);
		}
	}

	// Savings
	static class SavAcct extends Account {
		static final double IR = 5.0;

		SavAcct(String n, int a, double b) {
			super(n, a, "Savings", b);
		}

		void addInterest(int yrs) {
			if (yrs <= 0) {
				System.out.println("Years must be >0");
				return;
			}
			double interest = balance * (Math.pow(1 + IR / 100, yrs) - 1);
			balance += interest;
			System.out.printf("Interest ₹%.2f added for %d year(s)%n", interest, yrs);
		}

		void withdraw(double amt) {
			if (amt > balance)
				System.out.println("Insufficient balance!");
			else {
				balance -= amt;
				System.out.printf("Withdrawn ₹%.2f. New balance: ₹%.2f%n", amt, balance);
			}
		}
	}

	// Current
	static class CurAcct extends Account {
		static final double MIN_BAL = 1000.0, FEE = 100.0;

		CurAcct(String n, int a, double b) {
			super(n, a, "Current", b);
		}

		void withdraw(double amt) {
			if (amt > balance)
				System.out.println("Insufficient funds!");
			else {
				balance -= amt;
				System.out.printf("Withdrawn ₹%.2f. New balance: ₹%.2f%n", amt, balance);
				checkMin();
			}
		}

		void checkMin() {
			if (balance < MIN_BAL) {
				balance -= FEE;
				System.out.printf("Below min balance: ₹%.2f fee imposed. New balance: ₹%.2f%n", FEE, balance);
			}
		}
	}

	// Shared menu helper
	static int menu(Scanner sc, String[] options) {
		for (int i = 0; i < options.length; i++)
			System.out.println((i + 1) + ". " + options[i]);
		System.out.print("Choice: ");
		return sc.nextInt();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Customer name: ");
		sc.nextLine(); // to consume newline if needed
		String name = sc.nextLine();
		System.out.print("Account number: ");
		int accNo = sc.nextInt();
		System.out.print("Initial balance: ");
		double bal = sc.nextDouble();
		System.out.print("Type 1.Savings 2.Current : ");
		int type = sc.nextInt();

		if (type == 1) {
			SavAcct a = new SavAcct(name, accNo, bal);
			int opt;
			String[] opts = { "Deposit", "Display Balance", "Compute Interest", "Withdraw", "Exit" };
			do {
				System.out.println("\n--- Savings Menu ---");
				opt = menu(sc, opts);
				switch (opt) {
				case 1 -> {
					System.out.print("Deposit amount: ");
					a.deposit(sc.nextDouble());
				}
				case 2 -> a.display();
				case 3 -> {
					System.out.print("Years: ");
					a.addInterest(sc.nextInt());
				}
				case 4 -> {
					System.out.print("Withdraw amount: ");
					a.withdraw(sc.nextDouble());
				}
				case 5 -> System.out.println("Exiting...");
				default -> System.out.println("Invalid option");
				}
			} while (opt != 5);
		} else if (type == 2) {
			CurAcct a = new CurAcct(name, accNo, bal);
			int opt;
			String[] opts = { "Deposit", "Display Balance", "Withdraw", "Exit" };
			do {
				System.out.println("\n--- Current Menu ---");
				opt = menu(sc, opts);
				switch (opt) {
				case 1 -> {
					System.out.print("Deposit amount: ");
					a.deposit(sc.nextDouble());
				}
				case 2 -> a.display();
				case 3 -> {
					System.out.print("Withdraw amount: ");
					a.withdraw(sc.nextDouble());
				}
				case 4 -> System.out.println("Exiting...");
				default -> System.out.println("Invalid option");
				}
			} while (opt != 4);
		} else
			System.out.println("Invalid account type!");
		sc.close();
	}
}
