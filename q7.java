import java.util.Scanner;

/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    public static void main(String[] args){
    Scanner scan=new Scanner(System.in);
    char choice='y';
       
    while(choice == 'y')
        {
        System.out.println("Enter first number");
        double num1=scan.nextDouble();
        System.out.println("Enter second number");
        double num2=scan.nextDouble();
        scan.nextLine();
        System.out.println("Choose the operation:( +, -, *, /)");
        char operator=scan.next().charAt(0);  
        double output=0;
        switch(operator){
            case'+':
            output=num1+num2;
            break;
            case'-':
            output=num1-num2;
            break;
            case'*':
            output=num1*num2;
            break;
            case'/':
            output=num1/num2;
            break;
            default:
            System.out.println("You have entered wrong operator");
        }
        System.out.println(num1+" "+operator+" "+num2+ ": "+output);
        }
    System.out.println("Do you want to continue");
    choice=scan.next().charAt(0);
    }
}