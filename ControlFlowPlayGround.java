import javax.swing.*;
import java.math.BigDecimal;

public class ControlFlowPlayGround {
    public static void main(String[] args) {
        boolean someboolean=true;
        int i =30;
        int j =30;
        if(i==j)/// bolean expression comparing primitive variables
        {
            System.out.println("i and j are equal ");
        }
        BigDecimal bd1=new BigDecimal("35.13");
        BigDecimal bd2=new BigDecimal("35.13");
        if(bd1.equals(bd2))//boolean expression to  print Objects
        {
            System.out.println("bd1=bd2");
        }
        else
            System.out.println("bd1!=bd2");

        boolean k = (i==30);
        System.out.println("value of boolean k is "+k);
        if(i==30)
        {
            //somecode that executes that i equal to 30
            System.out.println("i is 30");
        }
        else
        {
            //some code taht when i is not 30
            System.out.println(" i is noit 30");
        }
        if(i==30 && k || i>21)
        {
            System.out.println("i is true");
        }
        else
        {
            System.out.println("i is false");
        }
        String str1="Eureka";
        if(str1 != null && !str1.isBlank())
        {
            System.out.println(str1.length());
        }
        else
        {
            System.out.println("str1 is either null or blank");
        }

       //teranry Operations
       double randomDobule=Math.random();
        String someString=null;
        if(randomDobule>0.5)
        {
            someString="Greater than 0.5";
        }
        else
            someString="LessThan 0.5";
        System.out.println("value of random Dobule is "+randomDobule+", some String is"+someString);
     String someOtherString=(randomDobule>0.5)?"Greater than 0.5":"less than 0.5";
        System.out.println("value of random Dobule is "+randomDobule+", some String is"+someOtherString);

//While Loop
        int x=8;
        while (x>0)
        {
            System.out.println("in While Loop, Value of x is"+x);
            x--;
        }
       Stock appleStock= new Stock("AAPL","Apple Inc",35,165);
        Stock appleStock2 = new Stock("AAPL", "Apple Inc", 35, 165);
        Stock appleStock1= new Stock("AAPL","Apple Inc",35,165);

    }
}
