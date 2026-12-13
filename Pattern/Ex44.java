/*		
54321
 5432
  543
   54
    5
  	*/
  	

class Ex44 {
    public static void main(String[] args) {

        for (int i = 5; i >= 1; i--) {

            // Spaces
            for (int sp = 5; sp > i; sp--) {
                System.out.print(" ");
            }

            // Numbers
            for (int j = 5; j >= i; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
