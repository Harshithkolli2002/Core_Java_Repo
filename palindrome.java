import java.lang.reflect.Array;
//"Write a Java program to check if a string is a palindrome.
//""abba"",...are palindromes
//""abcd"", ""test"" are not palindromes
import java.util.Arrays;

public class palindrome {
    public static void main(String[] args) {
        String str="abba";
        String strArr[]=str.split("");
        System.out.println(Arrays.toString(strArr));
        System.out.println(isitString(strArr));

    }
    public static boolean isitString(String str[])
    {
        int start =0;
        int end = str.length-1;
        while(start<end) {
            if (str[start].equals(str[end])) {
                start = start + 1;
                end = end - 1;
            } else
                return false;

        }
        return true;
    }

}
