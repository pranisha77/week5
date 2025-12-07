import java.util.Scanner;

/**
 * Write a description of class FixdepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixdepositNIB
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double processing_fee = 0.05;//0.5%
        int max_years = 5;
        double min_deposit = 1000;
        System.out.println("Welcome to Nepal Investment Bank FD Calculator");
        char choice = 'y';
        do{
            System.out.print("\nEnter deposit amount (min Rs. 1000): ");
            double principal = sc.nextDouble();
            if (principal < min_deposit) {
                System.out.println("Deposit must be at least Rs. 1000.");
                continue;
            }
             System.out.print("Enter duration in years (max 5): ");
            int years = sc.nextInt();
            if (years > max_years  || years <= 0) {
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
            double monthlyRate = rate / 12 / 100;
            double amount = principal * Math.pow(1 + monthlyRate, months);
            double processingFee = amount * processing_fee;
            double finalAmount = amount - processingFee;

            System.out.printf("Final amount after %d years: Rs. %.2f\n", years, finalAmount);
            System.out.printf("Processing fee deducted: Rs. %.2f\n", processingFee);

            System.out.print("\nDo you want to calculate another FD? (y/n): ");
            choice = sc.next().charAt(0);
        } while (choice == 'y' || choice == 'Y');

        System.out.println("Thank you for using NIB FD Calculator!");
        sc.close();

            


           

}}