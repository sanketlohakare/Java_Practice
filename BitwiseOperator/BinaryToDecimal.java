class BinaryToDecimal {

	public static void main(String[] args) {
		int binary=10101;
		int decimal = 0;
		int pow =0;

	 while (binary > 0) {
		int LastDigit = binary % 10;

		decimal=decimal +LastDigit*(int)Math.pow(2,pow); 

		binary= binary/10;
		pow++;

	}
		System.out.println("Decimal number is: " + decimal);
}
}