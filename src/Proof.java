public class Proof
{

     public static void main (String[] args){


         String a = "hello" ;
         String b = "World";
         System.out.println(System.identityHashCode(a));
         a = a+b;
         System.out.println(System.identityHashCode(a));
         System.out.println(a);
     }



}
