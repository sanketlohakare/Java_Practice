
class Clock12 {

    public static void main(String[] args) throws Exception {

        int hour = 0;
        while (hour < 24) {

            int min = 0;
            while (min < 60) {

                int h = hour % 12;

                if (h == 0) {
                    h = 12;
                }

                if (hour < 12) {
                    System.out.printf("%02d:%02d AM%n", h, min);
                }

                if (hour >= 12) {
                    System.out.printf("%02d:%02d PM%n", h, min);
                }

                Thread.sleep(2000);

                min++;
            }

            hour++;
        }
    }
}
