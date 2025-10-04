public class Countdowntimer {
    public static class Countdown implements Runnable {
        private int countfrom;

        public Countdown(int countfrom) {
            this.countfrom = countfrom;
        }

        public void run() {
            int i=0;
            while (true) {
                i = i +1;
                System.out.println(i);

            }

        }

        public static void main(String[] args) {

            Countdown time = new Countdown(10);

            Thread count = new Thread(time);

            count.start();
        }

    }
}
