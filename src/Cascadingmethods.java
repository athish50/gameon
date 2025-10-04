public class Cascadingmethods
{
    public static void CallA(){
        CallB();
        System.out.println("callA executed");

    }
     public static void CallB(){
        System.out.println("callB executed");

        CallC();
    }
    public static void  CallC(){
        System.out.println("callC executed");

    }
         public static void main(String []args){
      CallA();
      System.out.println("Inside main method");

    }



}
