class Classroom{

public static void main(String[] args) {
	 int seat= 1;
	 for (int row = 1;row<=5 ;row++) {
	 	System.out.print("Row" + row);

	 	for (int student =1;student < =8 ;student++) {
	 		System.out.print(seat +" ");
	 		seat++;
	 	}
	 	
	 }

}

}