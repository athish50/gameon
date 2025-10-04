import java.lang.StringBuffer;

public class Palindromechecker
 {
    public static void main(String []args)
    {
       String palindrome  = "rotor";

       palindrome.toUpperCase();
       palindrome.trim();
        StringBuffer myobj = new StringBuffer(palindrome);

        myobj.reverse();

        String reversed = myobj.toString();

        if(palindrome.equals(reversed)){
            System.out.print("its a palindrome");
        }else{
            System.out.print("its not a palindrome");
        }
    }


 }
