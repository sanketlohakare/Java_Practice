/*		
11111
 2222
  333
   44
    5
  	*/
  	
class Ex40 {
    public static void main(String[] args) {

        for (int i = 1; i<=5; i++) {

            // Spaces
            for (int sp = 1; sp < i; sp++) {
                System.out.print(" ");
            }

            // Numbers
            for (int j = 5; j >=i; j--) {
                System.out.print(i);
            }

            System.out.println();
        }
    }
}
