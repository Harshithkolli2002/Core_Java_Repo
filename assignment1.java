
//Write a method that takes in a String and 2 doubles as input, and returns the concatenated output of the input String and sum of the doubles.
//Example: Eureka 15.00 16.50 should return Eureka31.50 as output
public class assignment1
{
    public static void main(String[] args) {
        String Op=string2D("Eureka",15.00,16.50);
        System.out.println(Op);
    }

    /**
     *used string2D method to provide a solution.
     * @param
     * @param d1
     * @param d2
     * @return Strind
     */
    private static String string2D(String str, Double d1, Double d2)
    {
       double Sol=d1+d2;
       String strsol=str+Sol;
       return strsol;
    }

}
