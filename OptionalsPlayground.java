import java.util.Optional;

public class OptionalsPlayground {
    public static void main(String[] args){
    String inputString="Eureka";
        //String inputString=null;
        String outputString=null;
        if(inputString!=null)
        {
            outputString=inputString;
        }else {
            outputString="Whatever";
        }
        System.out.println(outputString);

        Optional<String> inputStrOptional = Optional.ofNullable(inputString);
        if(!inputStrOptional.isEmpty()){
            outputString=inputStrOptional.get();
        }else {
            outputString="Whatever";
        }
        System.out.println("outputString is "+outputString);

        String anotheroutputString=Optional.ofNullable(inputString).orElse("Whatever");
        System.out.println("another output string is "+anotheroutputString);
        inputStrOptional.ifPresent((str)-> System.out.println(str));
        inputStrOptional.ifPresent(System.out::println);


    }
}
