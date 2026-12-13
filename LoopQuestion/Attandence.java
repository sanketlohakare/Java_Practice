
class Attandence {
    public static void main(String[] args) {

        int seat = 1;

        for (int row = 1; row <= 5; row++) {

            System.out.print("Row " + row + ": ");

            for (int student = 1; student <= 6; student++) {

                System.out.print("Student " + seat + " ");
                seat++;
            }

            System.out.println();
        }
    }
}
