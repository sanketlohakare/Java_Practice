class Mobilebatttery{

	public static void main(String[] args) {
		int battery=100;
		int usage=5;
		int day=0;
		while(battery>=usage){
			battery= battery-usage;
			usage= usage +5;
			day++;

		}
		 System.out.println("Total Days: " + day);
        System.out.println("Remaining Battery: " + battery + "%");

	}
}