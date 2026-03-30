package co.java;

public class BinaryToDecimal {

	public static void main(String[] args) {
		int Binarynum=1011;
		int Decimalnum=0;
		int base=1;
		while(Binarynum>0) {
			int lastdigit=Binarynum%10;
			Decimalnum+=lastdigit*base;
			Binarynum/=10;
			base*=2;
		}
		System.out.println(Decimalnum);
			
		
		

	}

}
