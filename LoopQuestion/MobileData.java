class MobileData {

	public static void main(String[] args) {

		double  data=10;
		double usage=1;
		int day = 0;
		while(data>=usage){
			data= data-usage;
			day++;
			usage= usage+0.5;


		}
		System.out.println("Total Days: " + day);
        System.out.println("Remaining Data: " + data);
		
	}
}
