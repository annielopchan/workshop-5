import java.util.Scanner;

/**
 * Write a description of class scenarioQues here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scenarioQues
{ 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char choice = 'y';  

        while (choice == 'y' || choice == 'Y') {  
        System.out.print("Enter deposit amount (Rs.1000 or more): ");  
        double P = scan.nextDouble();  

        // Input duration in years  
        System.out.print("Enter duration in years (max 5 years): ");  
        int years = scan.nextInt();  

        // Input annual interest rate  
        System.out.print("Enter annual interest rate (8-12%): ");  
        double annualRate = scan.nextDouble();  

        // Calculate monthly rate and total months  
        double monthlyRate = annualRate / 12 / 100;  
        int months = years * 12;  

        // Calculate maturity amount before fee  
        double A = P * Math.pow(1 + monthlyRate, months); //A = maturity amount  

        // Calculate processing fee and final amount  
        double feeRate = 0.005;  
        double fee = A * feeRate;  
        double finalAmount = A - fee; 
        
        System.out.println("\n--- Fixed Deposit Details ---");  
        System.out.println("Principal: Rs. " + P);  
        System.out.println("Annual Interest Rate: " + annualRate + "%");  
        System.out.println("Duration: " + years + " years (" + months + " months)");  
        System.out.println("Maturity Amount before fee: Rs. " + String.format("%.2f", A));  
        System.out.println("Processing Fee (0.5%): Rs. " + String.format("%.2f", fee));  
        System.out.println("Final Amount: Rs. " + String.format("%.2f", finalAmount));  

        // Ask if user wants to calculate another FD  
        System.out.print("\nDo you want to calculate another FD? (y/n): ");  
        choice = scan.next().charAt(0); 
    }
        System.out.println("Thank you!");  
    }  
}  
