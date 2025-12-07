
import java.util.Scanner;

public class FixedDeposit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Enter deposit amount (minimum 1000): ");
            double P = sc.nextDouble();

            if (P < 1000) {
                System.out.println("Minimum deposit is Rs. 1000");
                continue;
            }

            System.out.print("Enter annual interest rate (8–12): ");
            double annualRate = sc.nextDouble();

            if (annualRate < 8 || annualRate > 12) {
                System.out.println("Rate must be between 8% and 12%");
                continue;
            }

            System.out.print("Enter duration in years (1–5): ");
            int years = sc.nextInt();

            if (years < 1 || years > 5) {
                System.out.println("Duration must be 1–5 years");
                continue;
            }

            double monthlyRate = annualRate / 100 / 12;
            int months = years * 12;

            double A = P * Math.pow(1 + monthlyRate, months);

            double feeRate = 0.005;
            double fee = A * feeRate;

            double finalAmount = A - fee;

            System.out.println("\n------ FD RESULT ------");
            System.out.println("Deposit Amount: Rs. " + P);
            System.out.println("Annual Interest Rate: " + annualRate + "%");
            System.out.println("Duration: " + years + " years");
            System.out.println("Maturity Amount (before fee): Rs. " + A);
            System.out.println("Processing Fee (0.5%): Rs. " + fee);
            System.out.println("Final Amount Received: Rs. " + finalAmount);
            System.out.println("------------------------\n");

            System.out.print("Do you want to calculate again? (yes/no): ");
            sc.nextLine();
            String again = sc.nextLine();

            if (!again.equalsIgnoreCase("yes")) {
                break;
            }
        }
    }
}
