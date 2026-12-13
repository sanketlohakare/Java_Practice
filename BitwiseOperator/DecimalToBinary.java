class DecimalToBinary{
	public static void main(String[] args) {
		
		int num= 83;
		int binary=0;
		int pow=0;
		while(num>0)
		{

		int remainder= num%2;
		binary= binary+remainder*(int)Math.pow(10,pow);
		num= num/2;
		pow++;
	}
		System.out.println("Conversion Of DecimalToBinary is "+ binary);

		//  Op ----> Conversion Of DecimalToBinary is 1010011
	
}}