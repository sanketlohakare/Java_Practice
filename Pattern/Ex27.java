
/*
                   1
                 1 2
               1 2 3
             1 2 3 4 
           1 2 3 4 5     
*/    

class Ex27 {
    public static void main(String[] args) {

        for (int i = 1; i <=5; i++) {

            // Spaces
            for (int sp = 5; sp >i; sp--) {
                System.out.print("  ");
            }

            // Numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}

