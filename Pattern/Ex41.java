/*		
55555
 4444
  333
   22
    1
  	*/
  	
class Ex41 {
    public static void main(String[] args) {

         for (int i = 5; i >= 1; i--) {

            // Spaces
            for (int sp = 5; sp >i; sp--) {
                System.out.print(" ");
            }

            // Numbers
            for (int j = 1; j <=i; j++) {
                System.out.print(i);
            }

            System.out.println();
        }
    }
}
