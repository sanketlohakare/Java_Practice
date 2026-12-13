
/*
               1
             2 2
           3 3 3
         4 4 4 4
       5 5 5 5 5
*/

class Ex25 {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            // Spaces
            for (int sp = 5; sp > i; sp--) {
                System.out.print("  ");
            }

            // Numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            System.out.println();
        }
    }
}

