
import java .util.*;

class FindThirdAngle{


	public static void main(String[] args) {
		

Scanner sc = new Scanner(System.in);

System.out.print(" Measurement of 1st angle - " );
double a1 = sc.nextDouble();

System.out.print(" Measurement of 2nd angle " );
double a2 = sc.nextDouble();

 double a3= 180-(a1+a2);

System.out.println("Angle of a3 is " + a3);
	}
}