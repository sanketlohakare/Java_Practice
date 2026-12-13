
/*
                    5
                  4 4
                3 3 3
              2 2 2 2
            1 1 1 1 1 
*/

class Ex26 {
    public static void main(String[] args) {

        for (int i = 5; i >=1; i--) {

            // Spaces
            for (int sp = 1; sp < i; sp++) {
                System.out.print("  ");
            }

            // Numbers
            for (int j = 5; j >= i; j--) {
                System.out.print(i + " ");
            }

            System.out.println();
        }
    }
}

