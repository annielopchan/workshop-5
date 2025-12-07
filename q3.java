
/**
 * Write a description of class q3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3
{
    public static void main (String [] args){
      int n = 1;
      int sum = 0;
      do{
          sum+=n*n;
          n++;
      }
      while(n<=10);
      System.out.println("Sum is:"+sum);
    }
}