import java.math.BigDecimal;
import java.math.BigInteger;

public class Harry {
    public static void main(String[] args) {
        int j=23,i=21;
        System.out.println("the sum of i+j is  "+(i+j));
        System.out.println("the sum of doubles fror d1 and d2 "+sumOfDobule(13.56,14.89));
        System.out.println(BooleanMtd());
        System.out.println(sumOfFloat(34.56f,242.34f));
        printChar( 'x', 'y');
        String s = String_Naming("Harshith", "Kolli");
        System.out.println("My name is "+s);
        playingWithObjects();
        BigDecimal bd01=new BigDecimal("136666666666666666666656");
        BigDecimal bd02=new BigDecimal("14.89");
        System.out.println("Product of d1 and d2  "+bd01.multiply(bd02));
    }
    private static void playingWithObjects()
    {
        //Assigning appleStock reference variable to anew instance of stock class
        //instantiated a ref variable called applestock of the type stock
        Stock appleStock = new Stock();
        appleStock.setTickerSymbol("AAPL");
        appleStock.setTickerName("Apple Inc");
        appleStock.setSector_id(34);
        appleStock.setSubsector_id(176);
        appleStock.setMarketCap(new BigInteger("30000000000000"));
        appleStock.setCurrentRatio(2.54);
        System.out.println(appleStock.getTickerSymbol());
        System.out.println(appleStock.getTickerName());
        System.out.println(appleStock.getMarketCap());
        Stock GoogleStock = new Stock("GOOG","Alphabet Inc",36,234);
//        GoogleStock.setTickerSymbol("GOOG");
//        GoogleStock.setTickerName("Alphabet Inc");
        GoogleStock.setMarketCap(new BigInteger("2500000000000"));
        System.out.println(GoogleStock.getMarketCap());
        System.out.println(GoogleStock.getTickerSymbol());
        System.out.println(GoogleStock.getTickerName());
        GoogleStock.setCurrentRatio(1.97);
        testPassByValueReference(GoogleStock,GoogleStock.getCurrentRatio());
        System.out.println("Google Stock current ratio "+GoogleStock.getCurrentRatio());
        System.out.println(Stock.someJunkmtd("hell"));

    }

    /**
     * method that is used to demonstrate pass by reference and pass by vakue and the manifestion of changes in value
     *
     * @param stock pass by ref, that changes underlying objects
     * @param currentRatio pass by value, that genrates another local variable with the same primitive value
     */
    private static void testPassByValueReference(Stock stock,double currentRatio)
{
 stock.setCurrentRatio(2.55);
 System.out.println("Current ratio from the method parameter is "+currentRatio);
}
    private static String String_Naming(String x,String y )
    {

        return x+" "+y;
    }

    private static void printChar(char firstChar,char secondChar) {
        System.out.println("concat of two chars "+firstChar+ " and "+secondChar + "= "+firstChar+secondChar);
    }

    private static double sumOfDobule(double d1, double d2) {
        return d1*d2;
    }
    /**
     * we are using float function to return float
     * @param f1
     * @param f2
     * @return float
     */
     static float sumOfFloat(float f1,float f2) {
       return f1+f2;
    }
    /**
     * this mtd returns the boolean value from boolean mtd-Java docs
     * @return Boolean b1
     */
    static boolean BooleanMtd() {
        boolean b1 =true;
        b1=false;
       return b1;
    }
}

