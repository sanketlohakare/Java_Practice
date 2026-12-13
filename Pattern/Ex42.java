/*		
12345
 1234
  123
   12
    1
  	*/
  	
class Ex42 {
    public static void main(String[] args) {

         for (int i = 5; i>=1; i--) {

            // Spaces
            for (int sp = 5; sp >i; sp--) {
                System.out.print(" ");
            }

            // Numbers
            for (int j = 1; j <=i; j++) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
