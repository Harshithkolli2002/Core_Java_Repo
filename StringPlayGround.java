public class StringPlayGround {
    public static void main(String[] args) {
        String s1="Eureka"; //String literal defination
        String s2= new String("tech");//Using the new keyword

        String s3="Eureka";
        String s4=new String("Eureka" );
        String concat=s1+s2;
        String anotherConcat=s1.concat(s2);
        //System.out.println(s1.equals(s3));
        System.out.println("concate string s1 and s2"+concat);
        System.out.println("concate using string function"+anotherConcat);
        System.out.println("length of string "+s4.length());
        System.out.println("Uppercase of the string"+anotherConcat.toUpperCase());//string immutability
        System.out.println("Character at position 3 of anotherConcat   "+anotherConcat.charAt(2));
        System.out.println("the subString for anotherConat is"+anotherConcat.substring(2,6));
        System.out.println(anotherConcat.indexOf("eka" ));
        //String Split
        String tickers="AAPL,GOOGL,MSFT,AMD,NVIDIA";
        String[] tickerArray= tickers.split(",");
        for(String eachTicker:tickerArray)
        {
            System.out.println("Print the tickers "+eachTicker);
        }

    }
}
