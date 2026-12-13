class Atm{

public static void main(String[] args) {
	
	double balance=1000;
	int amount = 100;
	int count=0;

	while(balance>=amount){
		balance= balance-amount;
		count++;

		amount = amount+50;

	}
	System.out.println("Total withdrawal count" + count);
	System.out.println("Remaning Balance" + balance);

}

}