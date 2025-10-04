public class Usingthreads {
    public static class Oddnumberprinter implements Runnable {
        private int maxint;

        public Oddnumberprinter(int maxint) {
            this.maxint = maxint;
        }
        public void run (){
               int i;
                for ( i = 1; i <= maxint ; i+=2)
                {
                 System.out.println(i);
                }

            }
        }
         public static void main(String []args){
        Oddnumberprinter newtask =new Oddnumberprinter(21);

         Thread evenThread = new Thread(newtask);
             evenThread.start();
    }

    }
