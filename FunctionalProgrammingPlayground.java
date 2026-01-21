import java.math.BigDecimal;
import java.util.function.*;

public class FunctionalProgrammingPlayground {
    public static void main(String[] args) {

        //Example for UnaryOperator
        UnaryOperator<String> stringConcatUO = (str) -> str+str; //Lambda Expression
//        UnaryOperator<String> stringConcatUO = (str) -> {
//            return str+str;
//        };



        System.out.println();
        System.out.println("Concat Strings using UO "+stringConcatUO.apply("Eureka"));
        System.out.println("Method Call for UO is "+stringConcat("Eureka"));
        System.out.println();

        //Example for BinaryOperator
        BinaryOperator<String> stringConcatTwoBO = (str1,str2) -> str1+str2;
        BinaryOperator<String> sc_MR = String::concat; // method reference Expression for Strings
        System.out.println("Method Call for BO is "+stringConcatTwo("Eureka","Technologies"));
        System.out.println("Concat Strings using BO "+stringConcatTwoBO.apply("Eureka","Technologies"));
        System.out.println("Concat Strings using BO with MR "+sc_MR.apply("Eureka","Technologies"));
        System.out.println();

        //Example for BinaryOperator BigDecimal
        BinaryOperator<BigDecimal> bdBO = (bd1,bd2) -> bd1.multiply(bd2);
//        BinaryOperator<BigDecimal> bdBO = (bd1,bd2) -> {
//            return bd1.multiply(bd2);
//        };
        BinaryOperator<BigDecimal> bdBO_MR = BigDecimal::multiply; //method reference Expression for BigDecimal
        System.out.println("Multiply BigDecimal values using BO: "+bdBO.apply(new BigDecimal(100),new BigDecimal(2)));
        System.out.println("Multiply BigDecimal values without BO: "+multiplyBD(new BigDecimal(100),new BigDecimal(2)));
        System.out.println("Multiply BigDecimal values using BO with MR: "+bdBO_MR.apply(new BigDecimal(100),new BigDecimal(2)));
        System.out.println();

        //Example for Consumer
        someConsumerMethod(10); //method

        Consumer<Integer> ci = (i) -> System.out.println("Consumer Code Input Value using Lambda Expression: "+i);
        ci.accept(10);
        Consumer<Integer> ci1 = System.out::println; //method reference equivalent
        ci1.accept(15);
        System.out.println();

        //Example for Supplier
        System.out.println("Supplier code Value generated from Supplier method: "+someSupplierMethod());
        Supplier<Double> sd = () -> Math.random(); //Lambda Expression
        System.out.println("Supplier code Value from lambda expression: "+sd.get());
        Supplier<Double> sd1 = Math::random; //Method reference
        System.out.println("Supplier code Value from method reference: "+sd1.get());

        //Example for predicate
        System.out.println();
        System.out.println("Predicate value: "+someJunkPredicate(5));
        Predicate<Integer> pi = (i) -> i>2;
        System.out.println("Predicate code Value from Lambda Expression: "+pi.test(5));
        Predicate<String> ps = (str) -> str.length()>10;
        System.out.println("Predicate code Value from Lambda Expression for String: "+ps.test("Eureka"));
//        Predicate<Integer> pi1 = Integer::compare;
//        System.out.println("Predicate code Value from method reference "+pi1.test(5));

        //Example for BiPredicate
        System.out.println();
        System.out.println("BiPredicate Value: "+somJunkBiPredicate("Eureka",new BigDecimal(100)));
        BiPredicate<String,BigDecimal> bpsi = (x,y) -> y.multiply(new BigDecimal(x.length())).compareTo(new BigDecimal("1000")) > 0;
        System.out.println("BiPredicate code Value using Lambda Expression: "+bpsi.test("Eureka",new BigDecimal(100)));

        //Example for Function
        System.out.println("Function Value:"+someFunctionLogic(new BigDecimal(50)));
        Function<BigDecimal,String> someLogicFMC=(bigDecimal -> "whatever"+bigDecimal);//lambda expression
        System.out.println("Function logic something using FNC FI is"+someLogicFMC.apply(new BigDecimal("58")));
         //Another example of funtion
        System.out.println("calculate String Length nul"+strLenMull("Eureka"));
        Function<String,Integer> strlrnMulFMC=(str)->str.length()*10;
        System.out.println("String length mul is using Fnc  is "+strlrnMulFMC.apply("Eureka"));
        Function<String, Integer>firstOperation= String::length;//MEthod reference
        System.out.println("Output after first operation"+firstOperation.apply("Eureka"));
        Function<String,Integer> secondOperation=firstOperation.andThen(integer -> integer*10);//lambda Expression
        System.out.println("Output after second operation"+secondOperation.apply("Eureka"));
        //Example of BiFunction
        BiFunction<String,BigDecimal,Integer>someBifunctionFI=(str,bd)->{
            BigDecimal someValue=bd.multiply(new BigDecimal(str.length()));
            return Integer.parseInt(someValue.toPlainString());
        };
        System.out.println("Some value of BiFuncMtd"+someBifunctionMtd("Eureka",new BigDecimal(100)));
        System.out.println("Some value Bifunc FIOp is "+someBifunctionFI.apply("Eureka",new BigDecimal(100)));
    }
    private static Integer someBifunctionMtd(String str, BigDecimal bd) {
        BigDecimal someValue=bd.multiply(new BigDecimal(str.length()));
        return Integer.parseInt(someValue.toPlainString());
    }
    private static Integer strLenMull(String str) {
        return str.length()*10;
    }

    private static String someFunctionLogic(BigDecimal bigDecimal) {
        return "Whatever"+bigDecimal;
    }

    private static boolean somJunkBiPredicate(String str, BigDecimal bd1) {
        return bd1.multiply(new BigDecimal(str.length())).compareTo(new BigDecimal("1000"))>0;
    }

    private static boolean someJunkPredicate(int i) {
        return i>2;
    }

    private static double someSupplierMethod() {
        return Math.random();
    }

    private static void someConsumerMethod(int i) {
        System.out.println("Consumer code Input Value is "+i);
    }

    private static BigDecimal multiplyBD(BigDecimal bigDecimal, BigDecimal bigDecimal1) {
        return bigDecimal.multiply(bigDecimal1);
    }

    private static String stringConcatTwo(String str1, String str2) {
        return str1+str2;
    }

    private static String stringConcat(String str) {
        return str+str;
    }
}