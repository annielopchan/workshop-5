import java.util.Scanner;

/**
 * Write a description of class q9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q9
{
   public static void main (String [] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a positive number: ");
        int num= scan.nextInt();
       
        int rev=0;
       
        while(num!=0){
            int r = num%10;
            rev = (rev*10)+r;
            num = num/10;
        }
        System.out.println("Reversed number is: "+rev);
      }
}