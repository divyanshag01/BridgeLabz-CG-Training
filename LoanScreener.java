import java.util.Scanner;

public class LoanScreener {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int creditScore = sc.nextInt();

        System.out.print("Enter Annual Income: ");
        double annualIncome = sc.nextDouble();

        System.out.print("Enter Debt Ratio (%): ");
        double debtRatio = sc.nextDouble();

        if (creditScore < 600) {
            System.out.println("Loan Decision: Rejected");
        }
        else if (creditScore >= 750 && debtRatio <= 40) {
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }
        else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35 && annualIncome >= 400000) {
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Loan Decision: Manual Review");
        }

        sc.close();
    }
}