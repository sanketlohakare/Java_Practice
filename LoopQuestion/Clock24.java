
class Clock24 {

    public static void main(String[] args) {

        int hour = 0;

        while (hour < 24) {

            int minute = 0;

            while (minute < 60) {

                int sec = 0;

                while (sec < 60) {

                    System.out.printf("%02d:%02d:%02d%n",
                                      hour, minute, sec);

                    sec++;
                }

                minute++;
            }

            hour++;
        }
    }
}
