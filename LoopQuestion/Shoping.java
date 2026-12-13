class Shoping{

	public static void main(String[] args) {
		
		int money = 2000;
		int Product_Price=200;
		int count=0;

		while(money>=Product_Price){

			money= money -Product_Price;
			Product_Price =Product_Price+100;
			count++;

		}
		  System.out.println("Products Bought: " + count);
        System.out.println("Remaining Money: " + money);
	}
}