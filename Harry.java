public class Harry {
    public static void main(String[] args) {
        int j=23,i=21;
        System.out.println("the sum of i+j is  "+(i+j));
        System.out.println("the sum of doubles fror d1 and d2 "+sumOfDobule(13.56,23.12));
        System.out.println(BooleanMtd());
        System.out.println(sumOfFloat(34.56f,242.34f));
        printChar( 'x', 'y');
        String s = String_Naming("Harshith", "Kolli");
        System.out.println("My name is "+s);
    }
    private static String String_Naming(String x,String y )
    {

        return x+" "+y;
    }

    private static void printChar(char firstChar,char secondChar) {
        System.out.println("concat of two chars "+firstChar+ " and "+secondChar + "= "+firstChar+secondChar);
    }

    private static double sumOfDobule(double d1, double d2) {
        return d1+d2;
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

