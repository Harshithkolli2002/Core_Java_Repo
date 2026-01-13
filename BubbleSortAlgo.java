//import java.lang.reflect.Array;
//import java.util.Arrays;
//import java.util.SortedMap;
//import java.util.Spliterator;
//
//public class BubbleSortAlgo {
//    public static void main(String[] args) {
//        int[]arr={6,4,3,1,2};
//        int solarr[]=SorAlgo(arr);
//        System.out.println(Arrays.toString(solarr));
//
//    }
//    public static int[] SorAlgo(int arr[])
//    {
//
//        for(int strt=0;strt< arr.length-1;strt++)
//        {
//            for(int strt1=0;strt1<arr.length-strt-1;strt1++)
//            {
//                if(arr[strt1]>arr[strt1+1])
//                {
//                    int temp=arr[strt1];
//                    arr[strt1]=arr[strt1+1];
//                    arr[strt1+1]=temp;
//                }
//            }
//        }
//        return arr;
//    }
//}


import java.lang.reflect.Array;
import java.util.Arrays;


public class BubbleSortAlgo {
    public static void main(String[] args) {
        //System.out.println(Arrays.toString(swapTwoNums(3,4)));
        int arr[]={6,5,4,3,2,1};
        System.out.println( Arrays.toString(bubbelSort(arr)));

    }

    /**
     * Performing bubble sort in Asc order .
     * @param arr
     * @return
     */
    public static int[] bubbelSort(int[]arr)
    {
        int digitPLace;
        int noOfiterations;
        for(digitPLace=0;digitPLace<arr.length-1;digitPLace++)
        {
            for(noOfiterations=0;noOfiterations<arr.length-1-digitPLace;noOfiterations++)
            {
                if(arr[noOfiterations]>arr[noOfiterations+1])
                {
                    swapTwoNums(arr,noOfiterations,noOfiterations+1);
                }
            }
        }
        return arr;

    }

    /**
     * Created mtd for swaping of 2 indexs in the array given that arr[index1 is greater] than arr[index2]
     * @param arr
     * @param index1
     * @param index2
     */
    public static void  swapTwoNums(int[]arr,int index1,int index2)

    {
        int temp;
        temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;

    }

}
