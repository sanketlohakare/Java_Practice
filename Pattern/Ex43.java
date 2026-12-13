/*		
54321
 4321
  321
   21
    1
  	*/
  	
class Ex43 {
    public static void main(String[] args) {

         for (int i = 5; i>=1; i--) {

            // Spaces
            for (int sp = 5; sp >i; sp--) {
                System.out.print(" ");
            }

            // Numbers
            for (int j = i; j>=1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }
}
