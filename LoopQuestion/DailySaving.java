class DailySaving{

public static void main(String[] args) {
	

	int day = 1;
	int saving= 10;
	int total=0;
	while(total<1000){

		total= total+saving;
		saving= saving +10;
		day++;
	}

	System.out.println("Total Days: " +(day-1);
        System.out.println("Total Saving: " + total);
}
}