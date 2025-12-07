import java.util.Scanner;

/**
 * Write a description of class Fixdepositnib2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Fixdepositnib2
{

 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final double processingratefee = 0.005;
        final int maxyears = 5;
        final double mindeposit = 1000;

        System.out.println("Welcome to Nepal Investment Bank FD Calculator");

        char choice = 'y';

        do {
           
            System.out.print("\nEnter deposit amount (min Rs. 1000): ");
            double principal = sc.nextDouble();
            if (principal < mindeposit ) {
                System.out.println("Deposit must be at least Rs. 1000.");
                continue;
            }

        
            System.out.print("Enter duration in years (max 5): ");
            int years = sc.nextInt();
            if (years <= 0 || years > maxyears) {
                System.out.println("Duration must be between 1 and 5 years.");
                continue;
            }

            
            System.out.print("Enter annual interest rate (8% to 12%): ");
            double rate = sc.nextDouble();
            if (rate < 8 || rate > 12) {
                System.out.println("Interest rate must be between 8% and 12%.");
                continue;
            }

            
            int months = years * 12;
            double monthlyrate = rate / 12 / 100;
            double maturityamount = principal * Math.pow(1 + monthlyrate, months);
            double fee = maturityamount * processingratefee;
            double finalAmount = maturityamount - fee;

            
            System.out.printf("Maturity amount before fee: Rs. %.2f\n", maturityamount);
            System.out.printf("Processing fee: Rs. %.2f\n", fee);
            System.out.printf("Final amount received: Rs. %.2f\n", finalAmount);

            
            System.out.print("\nDo you want to calculate another FD? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Thank you for using NIB FD Calculator!");
        sc.close();
    }
}
