import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapsPlayGround
{
    public static void main(String[] args)
    {
        Map<Integer, String> sectorMap = new HashMap<>();
        //compute -if absent and compute -if present examples (*****Both these insatance methods modify the underlying map****)
        //if the key is absent in the map then calculate a value using teh input function and add this entry(key,value) back into the map
        //if the key is present in the map ,just return the value for that entry, and the map remains unchanged
        String newValueis = sectorMap.computeIfAbsent(37, (key) -> "Whatever" + key);
        System.out.println("new calculated value is " + newValueis);

        String newPresentValue = sectorMap.computeIfPresent(10, (sectorID, sectorName) ->
        {
            return sectorID + sectorName;
        });

        //Getallsectos();
        List<String> tickerList =List.of("NVDA","GOOOGL","MSFT","AAPL","AMD","AMD","INTL","GOOGL","AAPL","AMD");
        //count the number of times each stock has been repeated
        Map<String,Integer> finalOutPutMap=new HashMap<>();
        tickerList.forEach(eachTicker->{
            Integer count=finalOutPutMap.get(eachTicker);
            if(count==null)
            {
                count=0;
            }
            count=count+1;
            finalOutPutMap.put(eachTicker,count);
        });
        System.out.println(finalOutPutMap);
        //count in cool way
        Map<String,Integer> anotherFinalOutput=new HashMap<>();
        tickerList.forEach(eachTicker->{
            Integer count= anotherFinalOutput.computeIfAbsent(eachTicker,(key)->0)+1;
            anotherFinalOutput.put(eachTicker,count);
        });
        System.out.println(anotherFinalOutput);



    }
}
