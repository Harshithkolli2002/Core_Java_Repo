import java.util.Arrays;

public class ArrayPlayGround {
    public static void main(String[] args) {
        int[] numArray=new int[]{1,2,3,4,5};
        int[] squarArray=new int[5];
        for(int i =0;i< numArray.length;i++)
        {
           squarArray[i]=numArray[i]*numArray[i];
        }
        System.out.println(Arrays.toString(squarArray));

        for (int i = squarArray.length-1; i >= 0; i--) {
            System.out.println("squarArray["+(i+1)+"]"+numArray[i]*numArray[i]);
        }
        for(int eachElement:squarArray)
        {
            System.out.println("the elements in array are "+eachElement);
        }

        String[] tickerArray=new String[]{"AAPL","GOOGL","MSFT","AMD","NVIDIA"};
        Arrays.sort(tickerArray);
        System.out.println(Arrays.toString(tickerArray));
        System.out.println(Arrays.toString(tickerArray));
        int [] anotherNumArray=new int[]{8,54,34,23,24,2};
        Arrays.sort(anotherNumArray);//arrays is a utility class provided by the java language which only has static methods that provide functionality based on inputs provided
        System.out.println(Arrays.toString(anotherNumArray));

    }
}
