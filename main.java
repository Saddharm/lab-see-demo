import java.util.*;

public class main{
public static void main(string[]  args){
  scanner sc = new scanner(system.in)
    int balance =0;

  System.out.println("enter deposite amount");
  balance +=sc.nextInt():

  System.out.println("enter the withdrawl amount");
  int w += sc.nextInt();

  if(w<=balance)
  balance -= w;
  System.out.println("Remaining balance : " + balance);
 else
  System.out.println("Insufficient balanse");
}
    
