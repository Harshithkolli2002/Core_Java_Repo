import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class listPlayground {
    public static void main(String[] args) {
        //one way of intializing
        ArrayList<String> myFirstArrayList1=new ArrayList<>();
        //Using interface polymorphisam
        List<String>removeList=new ArrayList<>();
          removeList.add("Google");

        List<String>myFirstArrayList2=new ArrayList<>();
    
        myFirstArrayList1.add("Apple");
        myFirstArrayList1.add("Nvidia");
        myFirstArrayList1.add("Google");
        myFirstArrayList2.add("Google");
        myFirstArrayList1.add("Microsoft");
        myFirstArrayList1.add("AMD");
        myFirstArrayList2.add("Microsoft");

        myFirstArrayList1.remove(1);
        myFirstArrayList1.add("Nvida");

        System.out.println("Size of the list "+myFirstArrayList1.size());
        System.out.println("The contents of the list "+myFirstArrayList1);
        System.out.println("Size of arrayList "+myFirstArrayList2.size());
        myFirstArrayList2.removeAll(removeList);
        System.out.println("Contents of array list2 is"+myFirstArrayList2);
        System.out.println("REMOVIED  ITEMPS"+removeList);
        System.out.println(myFirstArrayList2);
        System.out.println("does my first list contain Google "+myFirstArrayList1.contains("Google"));
        System.out.println("---------------------------------------------------------------------");
        System.out.println("---------------------------------------------------------------------");
        List<Stock> stockList=new ArrayList<>();
        stockList.add(new Stock("AAPL","Apple"));
        stockList.add(new Stock("Nvdia","Nvida"));
        stockList.add(new Stock("Msft","Microsoft"));
        stockList.add(new Stock("Amex","Amex"));
        System.out.println("---------------------------------------------------------------------");
        Collections.sort(myFirstArrayList1);
        System.out.println("My first array list after sort "+myFirstArrayList1);
        System.out.println("Stock list is "+stockList);
        System.out.println("Does APPL exists in Stock class?"+stockList.contains(new Stock("AAPL","Apple")));
        stockList.add(new Stock("AMD","American MANF."));
        System.out.println("Stock list is "+stockList);
        System.out.println("Does APPL exists in Stock class?"+stockList.indexOf(new Stock("AAPL","Apple")));
        List<Stock> reverseStock=stockList.reversed();
        System.out.println(reverseStock);
        System.out.println("--------------------------------");
        List<Stock> stockSubList=stockList.subList(1,4);
        System.out.println(stockSubList);
        for(int i=0;i<stockSubList.size();i++)
        {
            System.out.println(stockSubList.get(i));
        }
        System.out.println("------------------------------");
        for(Stock eachStock:stockList)
        {
            System.out.println(eachStock);
        }
        System.out.println("------------------------------");

        stockList.forEach(System.out::println);
        System.out.println("------------------------------");
        stockList.forEach(stock -> System.out.println(""+stock));
        System.out.println("-----------//WrapperClss//-------------------");
        int i =34;
        Integer iInt=i;
//        List<Integer> intlist=new ArrayList<>();
//        intlist.add(47);
//        intlist.add(48);
//        intlist.add(49);
        List<Integer> intlist=(List.of(47,48,49));
        int total=0;
        for (Integer eachElement : intlist) {
            total=total+eachElement;
        }
        System.out.println("Total of imtlist values in "+total);
       System.out.println("Does intlist contains 49?"+intlist.contains(49));
     // My First Stream
        List<Integer>intList=List.of(1,2,3,4,5,6,7,8,9);
        List<String> streamStringList=intList.stream()
                .filter(n ->n%2==0)
                .sorted(Comparator.comparing(Integer::intValue).reversed())
                .map((x)->"TEST"+x)
                .limit(2)//Same as limit in SQL
                .collect(Collectors.toList());
        System.out.println(streamStringList);
    }
}
