
class PersonSaving {

    public static void main(String[] args) {

        int saving = 10;
        int day = 1;
        int totalSaving = 0;

        while (day <= 30) {

            totalSaving = totalSaving + saving;

            System.out.println("Day = " + day +
                " Total Saving = " + totalSaving +
                " Daily Saving = " + saving);

            saving = saving + 10;
            day++;
        }

        System.out.println("Final Total Saving = " + totalSaving);
    }
}
